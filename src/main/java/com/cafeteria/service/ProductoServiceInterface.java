package com.cafeteria.service;

import com.cafeteria.entity.Producto;
import java.util.List;

public interface ProductoServiceInterface {
    List<Producto> obtenerTodos();
    Producto guardarProducto(Producto p, String tipoCliente);
}