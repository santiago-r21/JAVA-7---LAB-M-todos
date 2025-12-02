import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //!Peso
        double peso;
        boolean valpeso = false;
        do {
            System.out.println("Ingrese el peso para validar");
            peso = scanner.nextDouble();
            if (!Metodos.validarPeso(peso)) {
                System.out.println("Ingresar peso valido");
                valpeso = false;
                System.out.println(valpeso);
            } else {
                valpeso = true;
                System.out.println(valpeso);

            }
        } while (!valpeso);
        //!Distancia
        System.out.println("Ingrese la distancia");
        int km = scanner.nextInt();
        scanner.nextLine();
        //!Tipo de envio
        int valor;
        String tipo;
        do {
            System.out.println("Ingrese el tipo de pedido");
             tipo=scanner.nextLine();
            valor=Metodos.calcularRecargoTipo(tipo) ;
        }while (valor!=0 && valor!=15 && valor!=30);
        scanner.nextLine();
    String Rfinal=Metodos.generarResumen( peso, km, tipo);
        System.out.println(Rfinal);
    }
}