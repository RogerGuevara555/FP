package ies.dam;

import java.time.LocalDateTime;

public class Cajero {

    private final int MEMSIZE = 100;
    private int LIST_SIZE;
    private String idCajero;
    private movimiento[] mov;
    private int ultMov;

    public Cajero (String id) {this.idCajero = id;}

    public boolean realizarOperacion(Operacion op, CuentaBancaria cOrigen,
                                                   CuentaBancaria cDestino,
                                                   double importe,
                                                   LocalDateTime fecha) {
        boolean comprobacion;
        switch (op) {
            case INGRESAR -> comprobacion = cOrigen.enviarTransferencia(cDestino, importe);
            case RETIRAR  -> comprobacion = cDestino.enviarTransferencia(cOrigen, importe);
            default -> comprobacion = false;
        }
        if (comprobacion)
        return comprobacion;
    }

    public void registrarMovimiento (movimiento m) {
        // TODO
    };
    public void listaMov (CuentaBancaria c) {
        // TODO
    }

    private String getLiteral (Operacion op) {}
    private void generaCabecera (Operacion op) {}

}
