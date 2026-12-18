package com.example.restservice.figuras.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.client.RestTestClient;

/** Test de integracion: levanta la aplicacion completa. Lo ejecuta Failsafe en "mvn verify". */
@SpringBootTest(properties = "figuras.clave-registro=clave-de-prueba")
@AutoConfigureRestTestClient
class CalculadoraControllerIT {

    private static final String ROMBO = """
            import com.example.restservice.figuras.base.FiguraGeometrica

            class Rombo extends FiguraGeometrica {
                double calcularArea() { medida("diagonal1") * medida("diagonal2") / 2 }
                double calcularPerimetro() { 4 * medida("lado") }
            }
            """;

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
    void respondeErrorSiElTrianguloEsImposible() {
        cliente.get().uri("/calcular/Triangulo?lado1=1&lado2=1&lado3=10")
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.mensaje").isEqualTo("Esos lados no forman un triangulo");
    }

    @Test
    void registraUnaFiguraConLaClaveCorrecta() {
        cliente.post().uri("/registrar")
                .header("X-Clave-Registro", "clave-de-prueba")
                .contentType(MediaType.TEXT_PLAIN)
                .body(ROMBO)
                .exchange()
                .expectStatus().isOk();

        cliente.get().uri("/calcular/Rombo?diagonal1=6&diagonal2=8&lado=5")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.area").isEqualTo(24.0)
                .jsonPath("$.perimetro").isEqualTo(20.0);
    }

    @Test
    void rechazaElRegistroSinClave() {
        cliente.post().uri("/registrar")
                .contentType(MediaType.TEXT_PLAIN)
                .body(ROMBO)
                .exchange()
                .expectStatus().isForbidden();
    }

    @Test
    void rechazaElRegistroConClaveIncorrecta() {
        cliente.post().uri("/registrar")
                .header("X-Clave-Registro", "otra")
                .contentType(MediaType.TEXT_PLAIN)
                .body(ROMBO)
                .exchange()
                .expectStatus().isForbidden()
                .expectBody()
                .jsonPath("$.mensaje").isEqualTo("Clave de registro incorrecta");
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
