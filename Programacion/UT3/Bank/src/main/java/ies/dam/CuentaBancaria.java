package ies.dam;

public class CuentaBancaria {

    private String numeroSeriado;
    private double saldo;

    public String getNumeroSeriado() {return numeroSeriado;}
    public double getSaldo() {return saldo;}

    public CuentaBancaria(String numeroSeriado, double saldo) {
        this.numeroSeriado = numeroSeriado;
        this.saldo = saldo;
    }

    public boolean ingresarEnCuenta (double importe) {
        if (importe < 0)       return false;
        this.saldo += importe; return true ;
    }

    public boolean retirarDeCuenta (double exporte) {
        if (exporte < 0)       return false;
        this.saldo -= exporte; return true ;
    }

    public boolean enviarTransferencia (CuentaBancaria cDestino, double exporte) {
        if (exporte < 0) return false;
        retirarDeCuenta(exporte);
        cDestino.ingresarEnCuenta(exporte);
        return true ;
    }

    public static boolean enviarTransferencia (CuentaBancaria cOrigen, CuentaBancaria cDestino, double importe) {
        if (importe < 0) return false;
        cOrigen .retirarDeCuenta (importe);
        cDestino.ingresarEnCuenta(importe);
        return true ;
    }
}
