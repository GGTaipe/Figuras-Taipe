package com.example.restservice.figuras.api;

import static org.junit.jupiter.api.Assertions.assertThrows;

import com.example.restservice.figuras.motor.CargadorFiguras;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;

class CalculadoraControllerTests {

    @Test
    void sinClaveConfiguradaElRegistroQuedaDesactivado() {
        CalculadoraController controller =
                new CalculadoraController(new CargadorFiguras(new PathMatchingResourcePatternResolver()), "");

        assertThrows(RegistroNoAutorizadoException.class, () -> controller.registrar(null, "class A { }"));
        assertThrows(RegistroNoAutorizadoException.class, () -> controller.registrar("", "class A { }"));
    }
}
