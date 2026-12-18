package com.example.restservice.figuras.api;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.LinkedHashMap;
import java.util.Map;

import com.example.restservice.figuras.base.FiguraGeometrica;
import com.example.restservice.figuras.motor.CargadorFiguras;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalculadoraController {

    private final CargadorFiguras cargador;
    private final String claveRegistro;

    public CalculadoraController(CargadorFiguras cargador,
                                 @Value("${figuras.clave-registro:}") String claveRegistro) {
        this.cargador = cargador;
        this.claveRegistro = claveRegistro;
    }

    @GetMapping("/calcular/{nombre}")
    public Map<String, Object> calcular(@PathVariable String nombre,
                                        @RequestParam Map<String, String> medidas) throws ReflectiveOperationException {
        FiguraGeometrica figura = cargador.instanciar(nombre, medidas);
        Map<String, Object> respuesta = new LinkedHashMap<>();
        respuesta.put("figura", nombre);
        respuesta.put("medidas", medidas);
        respuesta.put("area", redondear(figura.calcularArea()));
        respuesta.put("perimetro", redondear(figura.calcularPerimetro()));
        return respuesta;
    }

    @PostMapping("/registrar")
    public String registrar(@RequestHeader(name = "X-Clave-Registro", required = false) String clave,
                            @RequestBody String codigoGroovy) {
        verificarClave(clave);
        return "Figura " + cargador.registrar(codigoGroovy) + " registrada";
    }

    /** El codigo Groovy se ejecuta en el servidor: sin una clave configurada, el registro queda desactivado. */
    private void verificarClave(String clave) {
        if (claveRegistro.isBlank()) {
            throw new RegistroNoAutorizadoException("El registro de figuras esta desactivado");
        }
        if (clave == null || !MessageDigest.isEqual(
                clave.getBytes(StandardCharsets.UTF_8), claveRegistro.getBytes(StandardCharsets.UTF_8))) {
            throw new RegistroNoAutorizadoException("Clave de registro incorrecta");
        }
    }

    private double redondear(double valor) {
        return Math.round(valor * 100) / 100.0;
    }
}
