package com.example.restservice.figuras.api;

import java.util.LinkedHashMap;
import java.util.Map;

import com.example.restservice.figuras.base.FiguraGeometrica;
import com.example.restservice.figuras.motor.CargadorFiguras;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalculadoraController {

    private final CargadorFiguras cargador;

    public CalculadoraController(CargadorFiguras cargador) {
        this.cargador = cargador;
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
    public String registrar(@RequestBody String codigoGroovy) {
        return "Figura " + cargador.registrar(codigoGroovy) + " registrada";
    }

    private double redondear(double valor) {
        return Math.round(valor * 100) / 100.0;
    }
}
