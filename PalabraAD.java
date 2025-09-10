import java.util.Scanner;

public class PalabraAD {
    public static void main(String[] args) {
        
        Scanner Scanner = new Scanner(System.in);
        String secreta = "java";
        String intento = "";

        while (!intento.equals(secreta)) {
            System.out.print("Adivina la palabra: ");
            intento = Scanner.nextLine();
        }

        System.out.println("¡Adivinaste!");

           Scanner.close();
    }

 
}
