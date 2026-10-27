import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //ej510();
        //ej511();
        ej512();
    }

    static void ej510 () {
        int[] nums = {2,3,12,14,25};
        System.out.println("Introduce una posición de la cadena siguiente (0-4) y un divisor");
        System.out.println(Arrays.toString(nums));
        Scanner input = new Scanner(System.in);

        try {
            int position = input.nextInt();
            int divisor = input.nextInt();
            double division = (double) nums[position]/divisor;
            System.out.printf("%d/%d = %.2f", nums[position], divisor, division);
        } catch (InputMismatchException e) {
            System.out.println("Debes introducir dos números");
            ej510();
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Debes introducir primero un número entre 0-4");
            ej510();
        }
    }

    static void ej511 () {
        double[] temps = {20.1,19.0,18.6};
        System.out.println("Introduce un día de estos tres últimos (0,1,2)");
        Scanner input = new Scanner(System.in);

        try {
            int dia = input.nextInt();
            double temp = temps[dia];
            System.out.println("La temperatura ese día fue de " + temp + "'C");
        } catch (InputMismatchException e) {
            System.out.println("Debes introducir un número (0, 1, o 2)");
            ej511();
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Debes introducir un número (0, 1, o 2)");
            ej510();
        }
    }

    static void ej512 () {
        int[] notas = new int[10];
        System.out.println("Introduce tu nota");
        Scanner input = new Scanner(System.in);

        try {
            notas[0] = input.nextInt();
            checkNota(notas[0]);
        } catch (InputMismatchException e) {
            System.out.println("La nota debe ser un número entero entre 0 y 10");
            ej512();
        } catch (IllegalArgumentException e) {
            System.out.println(":(");
            ej512();
        }
    }

    static void checkNota (int nota) {
        switch (nota) {
            case 0: case 1: case 2:
            case 3: case 4: System.out.println("Suspenso por la cara!!"); break;
            case 5: case 6: System.out.println("Aprobado por los pelos"); break;
            case 7: case 8: System.out.println("Medio aceptable"); break;
            case 9: case 10: System.out.println("Bien"); break;
            default: throw new IllegalArgumentException("Nota no válida, debe ser entre 0 y 10");
        }
    }
}

















