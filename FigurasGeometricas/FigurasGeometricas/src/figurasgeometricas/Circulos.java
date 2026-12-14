
package figurasgeometricas;

public class Circulos extends FigurasGeometricas {

    public Circulos(double valor1) {
        super(valor1);
    }

    @Override
    public double getArea() {
        return Math.PI*this.valor1;
    }

    @Override
    public double getPerimetro() {
        return Math.PI*this.valor1;
    }
    
}
