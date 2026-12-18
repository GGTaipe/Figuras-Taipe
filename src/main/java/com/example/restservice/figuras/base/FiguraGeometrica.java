package com.example.restservice.figuras.base;

import java.util.HashMap;
import java.util.Map;

public abstract class FiguraGeometrica {

    private final Map<String, Double> medidas = new HashMap<>();

    public void asignar(String nombre, double valor) {
        medidas.put(nombre, valor);
    }

    protected double medida(String nombre) {
        Double valor = medidas.get(nombre);
        if (valor == null) {
            throw new IllegalArgumentException("Falta la medida: " + nombre);
        }
        return valor;
    }

    public abstract double calcularArea();

    public abstract double calcularPerimetro();
}
