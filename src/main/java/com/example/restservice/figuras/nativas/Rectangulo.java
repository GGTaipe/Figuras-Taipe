package com.example.restservice.figuras.nativas;

import com.example.restservice.figuras.base.FiguraGeometrica;

public class Rectangulo extends FiguraGeometrica {

    @Override
    public double calcularArea() {
        return medida("base") * medida("altura");
    }

    @Override
    public double calcularPerimetro() {
        return 2 * (medida("base") + medida("altura"));
    }
}
