package com.cafeteria.controller;

import com.cafeteria.entity.Producto;
import com.cafeteria.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    @Autowired
    private ProductoService service;

//    @PostMapping
//    public Producto crear(@RequestBody Producto p) {
//        return service.guardarProducto(p);
//    }

    @PostMapping //notacion para indicar que este metodo responde a POST
    public Producto guardar(@RequestBody Producto p, @RequestParam(defaultValue = "NORMAL") String tipo) {
        return service.guardarProducto(p, tipo);
    }

    @GetMapping
    public java.util.List<Producto> listarTodos() {
        return service.obtenerTodos();
    }
}