import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        pedirHora();
    }

    static void pedirHora () {
        System.out.println("Introduce la hora militar separada por ':'");

        try {
            Scanner input = new Scanner(System.in);
            //input.useDelimiter(":");
            int hor = input.nextInt();
            int min = input.nextInt();

            if (!(hor>=0 && hor<=23)) {
                System.out.println("Hora incorrecta");
                return;
            }
            if (!(min>=0 && min<=59)) {
                System.out.println("Minutos incorrectos");
                return;
            }

            System.out.printf("Son las %d:%d", hor, min);
        } catch (InputMismatchException e) {
            System.out.println("Debes introducir números");
        }
    }
}



