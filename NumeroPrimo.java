import java.util.Scanner;

public class NumeroPrimo {
    public static void main(String[] args) {

        Scanner Scanner = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int n = Scanner.nextInt();

        boolean primo = true;

        if (n <= 1) {
            primo = false;
        } else {
            
            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    primo = false;
                    break;
                }
            }
        }

        if (primo==true) {
            System.out.println("Es primo");
        } else {
            System.out.println("No es primo");
        }

        Scanner.close();
    }
}
