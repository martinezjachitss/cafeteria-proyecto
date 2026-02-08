package com.cafeteria.strategy;

// Esta interfaz es el "Contrato".
// Cualquier clase que quiera calcular un precio DEBE seguir estas reglas.
public interface CalculadoraPrecioStrategy {

    // El método que ejecutará la lógica de negocio
    double calcular(double precioBase);

    // Este método nos servirá para identificar la estrategia en el Mapa
    // sin usar IFs (ej: "NORMAL", "ESTUDIANTE", "PROMO")
    String getTipo();
}