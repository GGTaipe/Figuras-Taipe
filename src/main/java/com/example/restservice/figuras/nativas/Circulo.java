package com.example.restservice.figuras.nativas;

import com.example.restservice.figuras.base.FiguraGeometrica;

public class Circulo extends FiguraGeometrica {

    @Override
    public double calcularArea() {
        double r = medida("radio");
        return Math.PI * r * r;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * medida("radio");
    }
}
