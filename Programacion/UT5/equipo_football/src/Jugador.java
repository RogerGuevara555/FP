public class Jugador {

    private String nombre;
    private String apellido;
    private PosJuego posicion;

    public Jugador () {}

    public Jugador (String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public Jugador (String nombre, String apellido, PosJuego posicion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.posicion = posicion;
    }


    public String getNombre() {return nombre;}
    public String getApellido() {return apellido;}
    public PosJuego getPosicion() {return posicion;}

    public void setNombre (String nombre) {this.nombre=nombre;}
    public void setApellido (String apellido) {this.apellido=apellido;}
    public void setPosicion (PosJuego posicion) {this.posicion = posicion;}
}
