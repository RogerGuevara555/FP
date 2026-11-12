public class Equipo {

    private final int MAX_JUG;
    private int numero;
    private String nombre;
    private String grupo;
    private Jugador[] jugadores;

    public Equipo () {
        this.MAX_JUG=1;
    }

    public Equipo (String nombre, String grupo) {
        this.nombre = nombre;
        this.grupo = grupo;
        this.MAX_JUG=1;
    }

    public Equipo (String nombre, String grupo, int numero, int MAX_JUG, Jugador[] plantilla) {
        this.nombre = nombre;
        this.grupo = grupo;
        this.numero = numero;
        this.MAX_JUG = MAX_JUG;
        this.jugadores = plantilla;
    }


    public String getNombre () {return this.nombre;}
    public String getGrupo () {return this.grupo;}
    public Jugador[] getJugadores () {return new Jugador[5];}

    public void setNombre (String nombre) {this.nombre = nombre;}
    public void setGrupo (String grupo) {this.grupo = grupo;}
    public void setJugadores (Jugador[] plantilla) {this.jugadores = plantilla;}
}
