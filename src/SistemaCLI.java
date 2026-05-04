import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaCLI {

    private List<FiguraGeometrica> listaFiguras = new ArrayList<>();

    private Scanner sc;

    public SistemaCLI() {
        sc = new Scanner(System.in);
    }

    public int menu(){
        System.out.println("Seleccione una opción: ");
        System.out.println("1.Crear Figura");
        System.out.println("2.Calcular Área");
        System.out.println("3.Calcular Perímetro");
        System.out.print(">> ");
        int opc = sc.nextInt();
        return opc;
    }

    public int tipoFigura(){
        System.out.println("Seleccione una opción: ");
        System.out.println("1.Circulo");
        System.out.println("2.Triangulo");
        System.out.println("3.Rectangulo");
        System.out.print(">> ");
        int opc = sc.nextInt();
        return opc;
    }

    public void crearFigura(){
        int opc = tipoFigura();
        switch (opc){
            case 1:
                System.out.print("Ingrese el radio del circulo: ");
                double radio = sc.nextDouble();
                Circulo circulo = new Circulo(radio);
                listaFiguras.add(circulo);
                break;
            case 2:
                System.out.println("Ingrese la longitud de los lados");
                System.out.print("Lado a: ");
                double a = sc.nextDouble();
                System.out.print("Lado b: ");
                double b = sc.nextDouble();
                System.out.print("Lado c: ");
                double c = sc.nextDouble();
                Triangulo triangulo = new Triangulo(a,b,c);
                listaFiguras.add(triangulo);
                break;
            case 3:
                System.out.print("Ingrese la base: ");
                double base = sc.nextDouble();
                System.out.print("Ingrese la altura: ");
                double altura = sc.nextDouble();
                Rectangulo rectangulo = new Rectangulo(base,altura);
                listaFiguras.add(rectangulo);
                break;
            default:
                System.out.println("No existe la opción");
                break;
        }
    }

    public void calcularArea(){
        int i = 0;
        System.out.println("Selecione la figura:");
        for (FiguraGeometrica figura : listaFiguras){
            System.out.println(i + ". " + figura.toString());
            i++;
        }
        System.out.print(">> ");
        int indice = sc.nextInt();
        System.out.println("El área es: " + listaFiguras.get(indice).calcularArea());
    }

    public void calcularPerimetro(){
        int i = 0;
        System.out.println("Selecione la figura:");
        for (FiguraGeometrica figura : listaFiguras){
            System.out.println(i + ". " + figura.toString());
            i++;
        }
        System.out.print(">> ");
        int indice = sc.nextInt();
        System.out.println("El perimetro es: " + listaFiguras.get(indice).calcularPerimetro());
    }
}
