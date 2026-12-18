package com.example.restservice.figuras.nativas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.example.restservice.figuras.base.FiguraGeometrica;
import org.junit.jupiter.api.Test;

class FigurasNativasTests {

    private static final double TOLERANCIA = 1e-9;

    @Test
    void cuadrado() {
        FiguraGeometrica figura = new Cuadrado();
        figura.asignar("lado", 3);

        assertEquals(9, figura.calcularArea(), TOLERANCIA);
        assertEquals(12, figura.calcularPerimetro(), TOLERANCIA);
    }

    @Test
    void rectangulo() {
        FiguraGeometrica figura = new Rectangulo();
        figura.asignar("base", 4);
        figura.asignar("altura", 2.5);

        assertEquals(10, figura.calcularArea(), TOLERANCIA);
        assertEquals(13, figura.calcularPerimetro(), TOLERANCIA);
    }

    @Test
    void circulo() {
        FiguraGeometrica figura = new Circulo();
        figura.asignar("radio", 2);

        assertEquals(4 * Math.PI, figura.calcularArea(), TOLERANCIA);
        assertEquals(4 * Math.PI, figura.calcularPerimetro(), TOLERANCIA);
    }

    @Test
    void triangulo() {
        FiguraGeometrica figura = new Triangulo();
        figura.asignar("lado1", 3);
        figura.asignar("lado2", 4);
        figura.asignar("lado3", 5);

        assertEquals(6, figura.calcularArea(), TOLERANCIA);
        assertEquals(12, figura.calcularPerimetro(), TOLERANCIA);
    }

    @Test
    void rechazaUnTrianguloImposible() {
        FiguraGeometrica figura = new Triangulo();
        figura.asignar("lado1", 1);
        figura.asignar("lado2", 1);
        figura.asignar("lado3", 10);

        assertThrows(IllegalArgumentException.class, figura::calcularArea);
        assertThrows(IllegalArgumentException.class, figura::calcularPerimetro);
    }

    @Test
    void avisaQueMedidaFalta() {
        FiguraGeometrica figura = new Rectangulo();
        figura.asignar("base", 4);

        IllegalArgumentException error =
                assertThrows(IllegalArgumentException.class, figura::calcularArea);
        assertEquals("Falta la medida: altura", error.getMessage());
    }
}
