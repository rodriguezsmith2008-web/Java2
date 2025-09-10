import java.util.Scanner;

public class PromedioN {
    public static void main(String[] args) {

        Scanner Scanner = new Scanner(System.in);
        double suma = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Ingrese nota " + i + ": ");
            double nota = Scanner.nextInt();

            suma += nota;
        }

        double promedio = suma / 5;

        System.out.println("Promedio: " + promedio);

        if (promedio >= 3) {
            System.out.println("EL proemdio es de "+ promedio+" es decir aprobaste");
        } else {
            System.out.println("EL proemdio es de "+ promedio+" es decir Repobaste");
        }

        Scanner.close();
    }
}
