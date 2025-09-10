import java.util.Scanner;

public class Reversa {
    public static void main(String[] args) {

        Scanner Scanner = new Scanner(System.in);
        System.out.print("Ingrese un número: ");

        int number = Scanner.nextInt();
        int invertido = 0;

        while (number > 0) {
            int digito = number % 10;
            invertido = invertido * 10 + digito;
            number = number / 10;
        }

        System.out.println("Número invertido: " + invertido);

        Scanner.close();
    }
}
