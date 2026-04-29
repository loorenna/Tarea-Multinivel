import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese código:");
        String codigo = sc.nextLine();

        System.out.println("Ingrese nombre:");
        String nombre = sc.nextLine();

        System.out.println("Ingrese edad:");
        int edad = sc.nextInt();

        System.out.println("Ingrese horas de clase:");
        int horas = sc.nextInt();

        System.out.println("Ingrese valor por hora:");
        double valorHora = sc.nextDouble();

        System.out.println("Ingrese publicaciones:");
        int publicaciones = sc.nextInt();

        PersonaAcademica p = new DocenteInvestigador(
                codigo, nombre, edad, horas, valorHora, publicaciones
        );

        p.mostrarDatos();
        p.describirRol();
        System.out.println("Pago final: $" + p.calcularPago());

        System.out.println("Pago con bono extra: $" +
                ((DocenteInvestigador) p).calcularPago(50));
    }
}