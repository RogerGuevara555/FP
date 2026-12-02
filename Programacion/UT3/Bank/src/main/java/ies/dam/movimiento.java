package ies.dam;

import java.time.LocalDateTime;

public class movimiento {

    CuentaBancaria cOrigen;
    CuentaBancaria cDestino;
    double importe;
    LocalDateTime fecha;
    String operacion;

    public movimiento(
        CuentaBancaria cOrigen,
        CuentaBancaria cDestino,
        double importe,
        LocalDateTime fecha,
        String operacion
    ) {
        this.cOrigen = cOrigen;
        this.cDestino = cDestino;
        this.importe = importe;
        this.fecha = fecha;
        this.operacion = operacion;
    }
}
