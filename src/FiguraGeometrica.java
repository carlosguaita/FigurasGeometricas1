public class FiguraGeometrica {

    private int lados = 0;
    private double area = 0;
    private double perimetro = 0;

    public FiguraGeometrica(int lados, double area, double perimetro) {
        this.lados = lados;
        this.area = area;
        this.perimetro = perimetro;
    }

    public FiguraGeometrica(int lados) {
        this.lados = lados;
    }

    public double calcularArea(){
        return 0;
    }

    public double calcularPerimetro(){
        return 0;
    }

    public double getArea() {
        return area;
    }

    public double getPerimetro() {
        return perimetro;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public void setPerimetro(double perimetro) {
        this.perimetro = perimetro;
    }

    public int getLados() {
        return lados;
    }

    @Override
    public String toString(){
        String tipoFigura = "";
        if (lados == 0){
            tipoFigura = "Circulo";
        }else if(lados == 3){
            tipoFigura = "Triangulo";
        } else if (lados == 4) {
            tipoFigura = "Rectangulo";
        }
        return tipoFigura;
    }
}
