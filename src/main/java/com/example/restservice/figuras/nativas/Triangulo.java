package com.example.restservice.figuras.nativas;

import com.example.restservice.figuras.base.FiguraGeometrica;

public class Triangulo extends FiguraGeometrica {

    @Override
    public double calcularArea() {
        double s = calcularPerimetro() / 2;
        return Math.sqrt(s * (s - medida("lado1")) * (s - medida("lado2")) * (s - medida("lado3")));
    }

    @Override
    public double calcularPerimetro() {
        return medida("lado1") + medida("lado2") + medida("lado3");
    }
}
