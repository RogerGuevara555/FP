public class Partido {

    private int numero;
    private int dia;
    private int mes;
    private int year;
    private Equipo equipo1;
    private Equipo equipo2;
    private int goles1;
    private int goles2;

    public Partido (
        int numero,
        int dia, int mes, int year,
        Equipo e1, Equipo e2,
        int pI, int pD
    ) {
        this.numero = numero;
        this.dia = dia;
        this.mes = mes;
        this.year = year;
        this.equipo1 = e1;
        this.equipo1 = e2;
        this.goles1 = pI;
        this.goles2 = pD;
    }
}
