package com.cafeteria.service;

import com.cafeteria.entity.Producto;
import com.cafeteria.repository.ProductoRepository;
import com.cafeteria.strategy.CalculadoraPrecioStrategy; // Importamos la interfaz
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ProductoService implements ProductoServiceInterface {

    // 1. Mantenemos el repositorio para la base de datos en Docker
    private final ProductoRepository repository;

    // 2. Definimos el Mapa que almacenará nuestras estrategias de descuento
    private final Map<String, CalculadoraPrecioStrategy> estrategias;

    // 3. Usamos el Constructor para la Inyección de Dependencias
    @Autowired
    public ProductoService(ProductoRepository repository, List<CalculadoraPrecioStrategy> listaEstrategias) {
        this.repository = repository;

        // Aquí ocurre la "magia": Convertimos la lista de clases @Component en un Mapa indexado por su Tipo
        this.estrategias = listaEstrategias.stream()
                .collect(Collectors.toMap(
                        strategy -> strategy.getTipo().toUpperCase(),
                        strategy -> strategy
                ));
    }

    // 4. Método modificado para aplicar la arquitectura de estrategias
    public Producto guardarProducto(Producto p, String tipoCliente) {
        // Buscamos la estrategia. Si no existe (o es nula), usamos la NORMAL por defecto.
        CalculadoraPrecioStrategy seleccionada = estrategias.getOrDefault(
                tipoCliente.toUpperCase(),
                estrategias.get("NORMAL")
        );

        // Aplicamos el cálculo
        double precioCalculado = seleccionada.calcular(p.getPrecio());
        p.setPrecio(precioCalculado);

        // Guardamos el objeto ya procesado en PostgreSQL
        return repository.save(p);
    }

    @Override
    public List<Producto> obtenerTodos() {
        return repository.findAll();
    }
}