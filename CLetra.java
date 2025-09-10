import java.util.Scanner;

public class CLetra {
    public static void main(String[] args) {

        Scanner Scanner = new Scanner(System.in);
        
        System.out.print("Escrube la frase ");
        String frase = Scanner.nextLine();
        System.out.print("Que letra quieres encontar? ");
        char letra = Scanner.next().charAt(0);

        int contador = 0;

        for (int i = 0; i < frase.length(); i++) {
            if (frase.charAt(i) == letra) {
                contador++;
            }
        }
        System.out.println("La letra aparece " + contador + " veces.");

        Scanner.close();
    }

}
