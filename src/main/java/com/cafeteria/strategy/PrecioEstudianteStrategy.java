package com.cafeteria.strategy;

import org.springframework.stereotype.Component;

@Component
public class PrecioEstudianteStrategy implements CalculadoraPrecioStrategy {
    @Override
    public double calcular(double precioBase) {
        return precioBase * 0.90; // Aplica el 10% de descuento
    }

    @Override
    public String getTipo() {
        return "ESTUDIANTE";
    }
}