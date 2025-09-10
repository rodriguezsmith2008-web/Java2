import java.util.Scanner;

public class Descendente {
    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);
        System.out.print("Ingrese un número: ");
        int number = Scanner.nextInt();

        for (int i = number; i >= 1; i--) {
            System.out.println(i);
        }

        Scanner.close();
    }
}
