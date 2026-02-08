package com.cafeteria.strategy;

import org.springframework.stereotype.Component;

@Component // Le dice a Spring: "Crea este objeto y guárdalo en tu contenedor"
public class PrecioNormalStrategy implements CalculadoraPrecioStrategy {
    @Override
    public double calcular(double precioBase) {
        return precioBase;
    }

    @Override
    public String getTipo() {
        return "NORMAL"; // Su identificador
    }
}