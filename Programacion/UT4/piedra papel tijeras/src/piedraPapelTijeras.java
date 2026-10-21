import java.util.Scanner;
import java.util.Random;

public class piedraPapelTijeras {


    public static void main (String[] args) {
        //player1_vs_player2(5);
        //player1_vs_PC(5);
        PC_vs_PC(5);
    }


    static void player1_vs_player2 (int maxRondas) {
        System.out.println("Jugadas por caracter\n(piedra: p, papel: a, tijeras: t, quit: q)");
        int[] pointsArray = new int[] {0,0,0}; // {pts_player1, pts_player2, empates}

        int i = 1;
        while (i<=maxRondas) {
            System.out.println("\nRonda " + i);

            char jugada1 = inputPlayer(1);
            if (jugada1 == 'q') break;
            if (jugada1 == 'o') continue;

            char jugada2 = inputPlayer(2);
            if (jugada2 == 'q') break;
            if (jugada1 == 'o') continue;

            int[][] resultados = resolverJugada(jugada1, jugada2, pointsArray);
            int winner = resultados[1][0]; // [pts, [-> winner <-] ] me interesa el winner
            pointsArray = resultados[0];
            printResolucion(jugada1, jugada2, winner);

            if (winner != 0) i++;
        }
        System.out.println("\nFin del juego");
        printPoints(pointsArray);
    }


    static void player1_vs_PC (int maxRondas) {
        System.out.println("Jugadas por caracter\n(piedra: p, papel: a, tijeras: t, quit: q)");
        int[] pointsArray = new int[] {0,0,0}; // {pts_player1, pts_player2, empates}

        int i = 1;
        while (i<=maxRondas) {
            System.out.println("\nRonda " + i);

            char jugada1 = inputPlayer(1);
            if (jugada1 == 'q') break;
            if (jugada1 == 'o') continue;

            char jugada2 = inputPC();

            int[][] resultados = resolverJugada(jugada1, jugada2, pointsArray);
            int winner = resultados[1][0]; // [pts, [-> winner <-] ] me interesa el winner
            pointsArray = resultados[0];
            printResolucion(jugada1, jugada2, winner);

            if (winner != 0) i++;
        }
        System.out.println("\nFin del juego");
        printPoints(pointsArray);
    }


    static void PC_vs_PC (int maxRondas) {
        System.out.println("Jueguen, máquinas");
        int[] pointsArray = new int[] {0,0,0}; // {pts_player1, pts_player2, empates}

        int i = 1;
        while (i<=maxRondas) {
            char jugada1 = inputPC();
            char jugada2 = inputPC();

            int[][] resultados = resolverJugada(jugada1, jugada2, pointsArray);
            int winner = resultados[1][0]; // [pts, [-> winner <-] ] me interesa el winner
            pointsArray = resultados[0];
            printResolucion(jugada1, jugada2, winner);

            if (winner != 0) i++;
        }
        System.out.println("\nFin del juego");
        printPoints(pointsArray);
    }


    static int[][] resolverJugada (char jugada1, char jugada2, int[] oldPts) {
        int[] pts = oldPts.clone();
        int[] winnerArr = new int[1];   // [0]->empate [1]->player1 [2]->player2
        char[] secuenciaDeDerrota = {'p','a','t','p'}; // Ley: Los primeros tres caracteres pierden siempre contra el próximo :D
        boolean j1Lose = false;

        for (int i=1; i<secuenciaDeDerrota.length; i++) {
            if (jugada1 == secuenciaDeDerrota[i-1] && jugada2 == secuenciaDeDerrota[i]) {
                j1Lose = true;
                break;
            }
        }

        if (jugada1 == jugada2) {pts[2]++; winnerArr[0]=0;}
        else if (j1Lose)        {pts[1]++; winnerArr[0]=2;}
        else                    {pts[0]++; winnerArr[0]=1;}
        return new int[][] {pts, winnerArr};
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

    static void printPoints (int[] stats) {
        int p1points = stats[0];
        int p2points = stats[1];
        int empates = stats[2];
        System.out.println("\nJugador1: " + p1points + " ptos");
        System.out.println("Jugador2: "   + p2points + " ptos");
        System.out.println("Han empatado: " + empates + " veces\n");
    }

    static void printResolucion (char jugada1, char jugada2, int winner) {
        String jug1 = corresponderChar(jugada1);
        String jug2 = corresponderChar(jugada2);
        String[] jugArr = {jug1, jug2};

        if (winner != 0)
            System.out.printf("%s vs %s : %s ----->   Gana el Jugador%s\n", jug1, jug2, jugArr[winner-1], winner);
        else
            System.out.printf("%s vs %s :  Empate!!\n", jug1, jug2);
    }
    static String corresponderChar (char jugada) {
        switch (jugada) {
            case 'p' : return " Piedra  ";
            case 'a' : return " Papel   ";
            case 't' : return " Tijeras ";
            default  : return "None";
        }
    }
}
