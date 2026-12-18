package com.example.restservice.figuras.motor;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

import com.example.restservice.figuras.base.FiguraGeometrica;
import com.example.restservice.figuras.nativas.Circulo;
import groovy.lang.GroovyClassLoader;
import jakarta.annotation.PostConstruct;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.stereotype.Component;

@Component
public class CargadorFiguras {

    private final ResourcePatternResolver recursos;
    private final GroovyClassLoader groovy = new GroovyClassLoader(getClass().getClassLoader());
    private final Map<String, Class<? extends FiguraGeometrica>> externas = new HashMap<>();

    public CargadorFiguras(ResourcePatternResolver recursos) {
        this.recursos = recursos;
    }

    @PostConstruct
    void cargarIniciales() throws IOException {
        for (Resource archivo : recursos.getResources("classpath:figuras/*.groovy")) {
            registrar(archivo.getContentAsString(StandardCharsets.UTF_8));
        }
    }

    public synchronized String registrar(String codigo) {
        Class<?> clase = groovy.parseClass(codigo);
        if (!FiguraGeometrica.class.isAssignableFrom(clase)) {
            throw new IllegalArgumentException(clase.getSimpleName() + " tiene que extender FiguraGeometrica");
        }
        externas.put(clase.getSimpleName(), clase.asSubclass(FiguraGeometrica.class));
        return clase.getSimpleName();
    }

    public FiguraGeometrica instanciar(String nombre, Map<String, String> medidas) throws ReflectiveOperationException {
        FiguraGeometrica figura = obtenerClase(nombre).getDeclaredConstructor().newInstance();
        medidas.forEach((clave, valor) -> figura.asignar(clave, Double.parseDouble(valor)));
        return figura;
    }

    private synchronized Class<? extends FiguraGeometrica> obtenerClase(String nombre) {
        if (externas.containsKey(nombre)) {
            return externas.get(nombre);
        }
        try {
            return Class.forName(Circulo.class.getPackageName() + "." + nombre).asSubclass(FiguraGeometrica.class);
        } catch (ClassNotFoundException | ClassCastException e) {
            throw new IllegalArgumentException("La figura " + nombre + " no esta disponible");
        }
    }
}
