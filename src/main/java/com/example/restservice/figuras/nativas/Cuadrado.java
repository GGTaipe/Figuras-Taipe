package com.example.restservice.figuras.nativas;

import com.example.restservice.figuras.base.FiguraGeometrica;

public class Cuadrado extends FiguraGeometrica {

    @Override
    public double calcularArea() {
        double l = medida("lado");
        return l * l;
    }

    @Override
    public double calcularPerimetro() {
        return 4 * medida("lado");
    }
}
