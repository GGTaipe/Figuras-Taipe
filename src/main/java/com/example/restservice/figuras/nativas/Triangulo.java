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
        double a = medida("lado1");
        double b = medida("lado2");
        double c = medida("lado3");
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException("Esos lados no forman un triangulo");
        }
        return a + b + c;
    }
}
