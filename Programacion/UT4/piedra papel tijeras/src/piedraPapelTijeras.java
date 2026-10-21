import java.util.Scanner;
import java.util.Random;

public class piedraPapelTijeras {


    public static void main (String[] args) {
        player1_vs_player2();
        //player1_vs_PC();
        //PC_vs_PC();
    }


    static void player1_vs_player2 () {
        System.out.println("Jugadas por caracter\n(piedra: p, papel: a, tijeras: t, quit: q)");
        int[] pointsArray = new int[] {0,0,0}; // {pts_player1, pts_player2, empates}

        while (true) {

            char jugada1 = inputPlayer(1);
            if (jugada1 == 'q') break;
            if (jugada1 == 'o') continue;

            char jugada2 = inputPlayer(2);
            if (jugada2 == 'q') break;
            if (jugada1 == 'o') continue;

            pointsArray = comprobarGanador(jugada1, jugada2, pointsArray);
            printPoints(pointsArray);
        }
        System.out.println("\nFin del juego");
        printPoints(pointsArray);
    }


    static void player1_vs_PC () {
        System.out.println("Jugadas por caracter\n(piedra: p, papel: a, tijeras: t, quit: q)");
        int[] pointsArray = new int[] {0,0,0}; // {pts_player1, pts_player2, empates}

        while (true) {

            char jugada1 = inputPlayer(1);
            if (jugada1 == 'q') break;
            if (jugada1 == 'o') continue;

            char jugada2 = inputPC();

            pointsArray = comprobarGanador(jugada1, jugada2, pointsArray);
            printPoints(pointsArray);
        }
        System.out.println("\nFin del juego");
        printPoints(pointsArray);
    }


    static void PC_vs_PC () {
        System.out.println("Jueguen, máquinas");
        int[] pointsArray = new int[] {0,0,0}; // {pts_player1, pts_player2, empates}

        int i = 1;
        while (i<=5) {
            char jugada1 = inputPC();
            char jugada2 = inputPC();
            pointsArray = comprobarGanador(jugada1, jugada2, pointsArray);
            i++;
        }
        System.out.println("\nFin del juego");
        printPoints(pointsArray);
    }


    static int[] comprobarGanador (char jugada1, char jugada2, int[] oldPts) {
        int[] pts = oldPts.clone();
        char[] secuenciaDeDerrota = {'p','a','t','p'}; // Ley: Los primeros tres caracteres pierden siempre contra el próximo :D
        boolean j1Lose = false;

        for (int i=1; i<secuenciaDeDerrota.length; i++) {
            if (jugada1 == secuenciaDeDerrota[i-1] && jugada2 == secuenciaDeDerrota[i]) {
                j1Lose = true;
                break;
            }
        }

        if (jugada1 == jugada2) {pts[2]++; System.out.print("\nEmpate!\n");}
        else if (j1Lose)        {pts[1]++; System.out.print("\nGana Player2\n");}
        else                    {pts[0]++; System.out.print("\nGana Player1\n");}
        return pts;
    }

    static void printPoints (int[] stats) {
        int p1points = stats[0];
        int p2points = stats[1];
        int empates = stats[2];
        System.out.println("\nJugador1: " + p1points + " ptos");
        System.out.println("Jugador2: "   + p2points + " ptos");
        System.out.println("Han empatado: " + empates + " veces\n");
    }

    static char inputPlayer (int playerNum) {
        System.out.printf("Jugada de P%d > ", playerNum);
        Scanner sc = new Scanner(System.in);
        char jugada;

        String jugadaString = sc.nextLine();
        if (!"patq".contains(jugadaString)) {
            System.out.println("\nJugada incorrecta\n");
            jugada = 'o'; //other
        } else {
            jugada = jugadaString.charAt(0);
        }

        return jugada;
    }
    static char inputPC () {
        Random rn = new Random();
        char jugada = ' ';
        int rng = rn.nextInt(3);
        switch (rng) {
            case 0 : jugada = 'p'; break;
            case 1 : jugada = 'a'; break;
            case 2 : jugada = 't'; break;
        }
        return jugada;
    }
}
