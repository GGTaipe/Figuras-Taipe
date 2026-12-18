import com.example.restservice.figuras.base.FiguraGeometrica

class Pentagono extends FiguraGeometrica {

    double calcularArea() {
        def lado = medida("lado")
        Math.sqrt(5 * (5 + 2 * Math.sqrt(5))) / 4 * lado * lado
    }

    double calcularPerimetro() {
        5 * medida("lado")
    }
}
