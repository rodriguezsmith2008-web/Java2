import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        
        Scanner Scanner = new Scanner(System.in);

        System.out.print("Ingrese el primer número: ");
        int a = Scanner.nextInt();

        System.out.print("Ingrese el segundo número: ");
        int b = Scanner.nextInt();

        System.out.print("Ingrese la operación (+, -, *, /): ");
        int opcion = Scanner.nextInt();

        switch (opcion) {
            case '+':
                System.out.println("Resultado: " + (a + b));
                break;
            case '-':
                System.out.println("Resultado: " + (a - b));
                break;
            case '*':
                System.out.println("Resultado: " + (a * b));
                break;
            case '/':
                if (b == 0) {
                    System.out.println("Error: división por cero");
                } else {
                    System.out.println("Resultado: " + (a / b));
                }
                break;
            default:
                System.out.println("Operación no válida");
        }

        Scanner.close();
    }
}
