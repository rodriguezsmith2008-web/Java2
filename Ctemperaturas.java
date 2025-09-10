import java.util.Scanner;

public class Ctemperaturas {
    public static void main(String[] args) {

        Scanner Scanner = new Scanner(System.in);
        System.out.print("ingrese grados Celsius: ");

        double Celsius= Scanner.nextInt();
        double Fahrenheit = (Celsius * 1.8) + 32;
        double Kelvin =  (Celsius + 273.15);
        
        System.out.println("Fahrenheit: " + Fahrenheit);
        System.out.println("Kelvin: " + Kelvin);


        Scanner.close();
    }
}
