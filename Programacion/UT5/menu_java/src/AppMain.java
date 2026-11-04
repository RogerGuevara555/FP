import java.util.Scanner;

public class AppMain {
    public static final int MAX_PLAZAS = 40;
    public static final int NUM_OPC = 5;

    // -- Menu

    static  String[] menu = new String[NUM_OPC];
    static boolean[] miGaraje = new boolean [MAX_PLAZAS];
    static  String[] opcsPpal = {
            "Inicializa Garaje",
            "Ocupación Garaje",
            "Buscar plaza libre",
            "Ocupar plaza",
            "Dibuja Garaje"
    };
    // ej603 **** Aparcamiento (funciones de utilidad)
    public static void main(String[] args) {

        boolean salir = false;
        // inicialización
        initMenu(opcsPpal);
        while (!salir){

            // pintar el menu
            pinta_menu(menu);
            switch (elige_opcion()){

                case 1: {
                    ejecuta_1();
                    break;
                }
                case 2: {
                    ejecuta_2();
                    break;
                }
                case 3: {
                    ejecuta_3();
                    break;
                }
                case 4: {
                    ejecuta_4();
                    break;
                }
                case 5: {
                    ejecuta_5();
                    break;
                }
                case 0: {
                    salir = true;
                    break;
                }
                default:
                    //System.out.println("ERROR OPCION NO CONTEMPLADA");
            } // end switch



        } // wend



//        try {
//            boolean b = estaLibre(miGaraje, 500);
//        } catch (ArrayIndexOutOfBoundsException e) {
//            System.out.println("Numero de plaza inexistente");
//        }
//        initGaraje(miGaraje);   // Inicializar el garaje
//        for (int i=0; i<  MAX_PLAZAS/2; i++){
//            ocupaPlaza(miGaraje);
//        }
//        dibujaGaraje(miGaraje, 5);
    } // main

    // --- Metodos para gestionar el menu


    public static void initMenu(String[] _opciones){
//        for (int i = 0; i < NUM_OPC; i++){
//            menu[i] = _opciones[i];
//        }
        menu = _opciones;

    }
    public static void pinta_menu(String[] menu) {
        System.out.println();
        for (int i = 0; i < NUM_OPC; i++){
            System.out.println((i+1)+". "+ menu[i]);
        }
        System.out.println("0. Salir");
        System.out.println();
    }
    public static int elige_opcion() {
        Scanner sc = new Scanner(System.in);
        int opc = -1;
        try {
            System.out.print("Elije opcion: ");
            opc = sc.nextInt();
            if (opc >NUM_OPC || opc < 0){
                System.out.println("opcion fuera de rango");
                opc = -1;
            }
        } catch (Exception e) {
            System.out.println("opcion no valida");
        }
        return opc;
    }


    public static void  ejecuta_1(){
        initGaraje(miGaraje);
    }

    public static void  ejecuta_2(){
        System.out.println("Plazas libres: " + plazasLibres(miGaraje));
    }

    public static void  ejecuta_3(){
        System.out.println("Plaza libre: " + buscaPrimera(miGaraje));
    }

    public static void  ejecuta_4(){
        ocupaPlaza(miGaraje);
    }

    public static void  ejecuta_5(){
        dibujaGaraje(miGaraje, 5);
    }

    /**
     * Inicializa el garaje ( lo vacía )
     * @param garaje array a inicializar
     */
    public static void  initGaraje(boolean[] garaje){
        for (int i=0; i< garaje.length;i++){
            garaje[i]=true;     // True -> Libre
        }
        //Arrays.fill(garaje, true);
    }

    /**
     * Comprueba si una plaza esta libre
     * @param garaje    garaje donde se realiza la búsqueda
     * @param plaza     plaza concreta. Si el índice se sale de los limites genera una excepción
     * @return          true -> plaza libre // false --> plaza ocupada
     * @throws ArrayIndexOutOfBoundsException
     */
    public static boolean estaLibre(boolean[] garaje, int plaza)
    throws ArrayIndexOutOfBoundsException
    {
        return garaje[plaza];
    }


    /**
     * Busca la primera plaza libre ( con ´número mas bajo')
     * @param garaje  garaje donde se realiza la búsqueda
     * @return número de la plaza , -1 si no hay plazas libres
     */
    public static int buscaPrimera(boolean[] garaje){
        for (int i=0; i< garaje.length;i++){
            if (estaLibre(garaje,i)) return i;     // True -> Libre
        }
        return -1;          // No hay ninguna libre
    }

    /**
     * Busca la última plaza libre ( con ´número mas alto')
     * @param garaje  garaje donde se realiza la búsqueda
     * @return número de la plaza, -1 si no hay plazas libres
     */
    public static int buscaUltima(boolean[] garaje){
        for (int i=garaje.length;i>=0; i--){
            if (estaLibre(garaje,i)) return i;     // True -> Libre
        }
        return -1;
    }

    /**
     * Busca una plaza al azar
     * @param garaje   garaje donde se realiza la búsqueda
     * @return número de la plaza, -1 si el garaje está lleno
     */
    public static int buscaAzar(boolean[] garaje){
        if (plazasLibres(garaje)>0){
            do {
                int plaza = (int) (Math.random()*MAX_PLAZAS);   // Estoy accediendo de forma directa
                if (estaLibre(garaje,plaza)) return plaza;      // a los elementos del array
            } while (true);
        }
        return -1;
    }

    /**
     * ocupa una plaza al azar
     * @param garaje  garaje donde se realiza la búsqueda
     * @return número de la plaza -1 si no se puede ocupar
     */
    public static boolean ocupaPlaza(boolean[] garaje){
        boolean resultado = false;
        int miPlaza = buscaAzar(garaje);
        if (miPlaza>0){
            garaje[miPlaza] = false;        // ocupada
            resultado = true;               // pude ocupar la plaza
        }
        return resultado;
    }

    /**
     * Retorna el número de plazas libres que existe en el garaje
     * @param garaje garaje donde se realiza la búsqueda
     * @return número de plazas libres
     */
    public static int plazasLibres(boolean[] garaje){
        int cuantas = 0;
        for (boolean plaza : garaje){
            if (plaza) cuantas++;
        }
        return cuantas;
    }

    /**
     * Dibuja sinóptico del garaje
     * @param garaje  garaje donde se realiza la búsqueda
     * @param ancho anchura del sinóptico
     */
    public static void dibujaGaraje(boolean[] garaje, int ancho){

        int cols = 0;
        for (int i=0; i< garaje.length;i++){
            if (cols == 0) System.out.printf("%3s    ",(i+1) );
            System.out.print((garaje[i]?"O ":"X "));
            cols++;
            if (cols==ancho) {
                System.out.println();
                cols=0;
            }
        }

    }

}