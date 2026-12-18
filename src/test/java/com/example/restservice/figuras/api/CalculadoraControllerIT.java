package com.example.restservice.figuras.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.client.RestTestClient;

/** Test de integracion: levanta la aplicacion completa. Lo ejecuta Failsafe en "mvn verify". */
@SpringBootTest
@AutoConfigureRestTestClient
class CalculadoraControllerIT {

    @Autowired
    private RestTestClient cliente;

    @Test
    void calculaUnaFiguraNativa() {
        cliente.get().uri("/calcular/Cuadrado?lado=3")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.figura").isEqualTo("Cuadrado")
                .jsonPath("$.area").isEqualTo(9.0)
                .jsonPath("$.perimetro").isEqualTo(12.0);
    }

    @Test
    void calculaElPentagonoCargadoDesdeGroovy() {
        cliente.get().uri("/calcular/Pentagono?lado=2")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.area").isEqualTo(6.88)
                .jsonPath("$.perimetro").isEqualTo(10.0);
    }

    @Test
    void respondeErrorSiFaltaUnaMedida() {
        cliente.get().uri("/calcular/Cuadrado")
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.mensaje").isEqualTo("Falta la medida: lado");
    }

    @Test
    void respondeErrorSiLaFiguraNoExiste() {
        cliente.get().uri("/calcular/Hexagono?lado=1")
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.mensaje").isEqualTo("La figura Hexagono no esta disponible");
    }
}
