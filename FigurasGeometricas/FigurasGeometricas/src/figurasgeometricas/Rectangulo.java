
package figurasgeometricas;

public class Rectangulo extends FigurasGeometricas {
    protected double valor2;

    public Rectangulo(double valor2, double valor1) {
        super(valor1);
        this.valor2 = valor2;
    }

    public void setValor2(double valor2) {
        this.valor2 = valor2;
    }

    public double getValor2() {
        return valor2;
    }
    
    @Override
    public double getArea() {
        return this.valor1*this.valor2;
    }

    @Override
    public double getPerimetro() {
        return 2*this.valor1 + 2*this.valor2;
    }
    
}
