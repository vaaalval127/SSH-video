import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Calculadora básica ===");
        System.out.print("Ingrese el primer número: ");
        double num1 = sc.nextDouble();

        System.out.print("Ingrese el segundo número: ");
        double num2 = sc.nextDouble();

        System.out.println("\nSeleccione la operación:");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicación");
        System.out.print("Opción: ");
        int opcion = sc.nextInt();

        double resultado = 0;

        if (opcion == 1) {
            resultado = num1 + num2;
            System.out.println("Resultado de la suma: " + resultado);
        } else if (opcion == 2) {
            resultado = num1 - num2;
            System.out.println("Resultado de la resta: " + resultado);
        } else if (opcion == 3) {
            resultado = num1 * num2;
            System.out.println("Resultado de la multiplicación: " + resultado);
        } else {
            System.out.println("Opción inválida");
        }

        sc.close();
    }
}
