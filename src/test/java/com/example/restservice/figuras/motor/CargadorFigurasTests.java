package com.example.restservice.figuras.motor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import com.example.restservice.figuras.base.FiguraGeometrica;
import com.example.restservice.figuras.nativas.Cuadrado;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;

class CargadorFigurasTests {

    private final CargadorFiguras cargador = new CargadorFiguras(new PathMatchingResourcePatternResolver());

    @Test
    void instanciaUnaFiguraNativaConSusMedidas() throws Exception {
        FiguraGeometrica figura = cargador.instanciar("Cuadrado", Map.of("lado", "2.5"));

        assertInstanceOf(Cuadrado.class, figura);
        assertEquals(6.25, figura.calcularArea(), 1e-9);
    }

    @Test
    void registraUnaFiguraGroovy() throws Exception {
        String nombre = cargador.registrar("""
                import com.example.restservice.figuras.base.FiguraGeometrica

                class Rombo extends FiguraGeometrica {
                    double calcularArea() { medida("diagonal1") * medida("diagonal2") / 2 }
                    double calcularPerimetro() { 4 * medida("lado") }
                }
                """);
        FiguraGeometrica figura =
                cargador.instanciar(nombre, Map.of("diagonal1", "6", "diagonal2", "8", "lado", "5"));

        assertEquals("Rombo", nombre);
        assertEquals(24, figura.calcularArea(), 1e-9);
        assertEquals(20, figura.calcularPerimetro(), 1e-9);
    }

    @Test
    void rechazaUnaClaseQueNoEsFigura() {
        assertThrows(IllegalArgumentException.class, () -> cargador.registrar("class Intruso { }"));
    }

    @Test
    void rechazaUnaFiguraDesconocida() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> cargador.instanciar("Hexagono", Map.of("lado", "1")));
        assertEquals("La figura Hexagono no esta disponible", error.getMessage());
    }
}
