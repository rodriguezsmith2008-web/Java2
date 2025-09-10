import java.util.Scanner;

public class CDigitos {
    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);
        System.out.print("Ingrese un número: ");
        int Number= Scanner.nextInt();
        int contador = 0;

        if (Number== 0) {
        contador = 1;
        while (Number!= 0) {
            contador++;
            Number= Number/ 10;
        }

        System.out.println("Cantidad de dígitos: " + contador);
    }
    Scanner.close();
}
}
