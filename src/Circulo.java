public class Circulo extends FiguraGeometrica {

    private double diametro;
    private double radio;

    public Circulo(double radio) {
        super(0);
        this.diametro = 2 * radio;
        this.radio = radio;
    }

    @Override
    public double calcularArea(){
        double area = Math.PI * Math.pow(this.radio,2);
        setArea(area);
        return getArea();
    }

    @Override
    public double calcularPerimetro(){
        double perimetro = diametro * Math.PI;
        setPerimetro(perimetro);
        return getPerimetro();
    }

}
