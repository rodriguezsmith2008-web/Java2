import java.util.Scanner;

public class ContarVyC {
    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);

        System.out.print("Ingrese una palabra: ");
        String palabra = Scanner.nextLine().toLowerCase();

        int vocales = 0;
        int consonantes = 0;

        for (int i = 0; i < palabra.length(); i++) {
            char c = palabra.charAt(i);

            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                vocales++;
            } else  { 
                consonantes++;
            }
        }

        System.out.println("Vocales: " + vocales);
        System.out.println("Consonantes: " + consonantes);

        Scanner.close();
    }
}
