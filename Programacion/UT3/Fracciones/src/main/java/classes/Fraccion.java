package classes;

public class Fraccion {

    private final int numerador;
    private final int denominador;

    public Fraccion (int num, int deno) {
        this.numerador = num;
        this.denominador = deno;
    }

    @Override
    public String toString() {
        return numerador + "/" + denominador;
    }

    public int getNumerador () {return numerador;}
    public int getDenominador () {return denominador;}


    public Fraccion sum (Fraccion operando) {

        int numerador2   = operando.getNumerador();
        int denominador2 = operando.getDenominador();

        int newNum = numerador*denominador2 + numerador2*denominador;
        int newDeno = denominador * denominador2;

        int mcd  = mcd(newNum, newDeno);
        newDeno /= mcd;
        newNum  /= mcd;

        return new Fraccion(newNum, newDeno);
    }

    public Fraccion res (Fraccion operando) {

        int numerador2   = operando.getNumerador();
        int denominador2 = operando.getDenominador();

        int newNum = numerador*denominador2 - numerador2*denominador;
        int newDeno = denominador * denominador2;

        int mcd  = mcd(newNum, newDeno);
        newDeno /= mcd;
        newNum  /= mcd;

        return new Fraccion(newNum, newDeno);
    }

    public Fraccion mul (Fraccion operando) {

        int numerador2 = operando.getNumerador();
        int denominador2 = operando.getDenominador();

        int newNum  = numerador   * numerador2;
        int newDeno = denominador * denominador2;
        int mcd  = mcd(newNum, newDeno);
        newDeno /= mcd;
        newNum  /= mcd;

        return new Fraccion(newNum, newDeno);
    }

    public Fraccion div (Fraccion operando) {

        int numerador2 = operando.getNumerador();
        int denominador2 = operando.getDenominador();

        int newNum  = numerador   * denominador2;
        int newDeno = denominador * numerador2;
        int mcd  = mcd(newNum, newDeno);
        newDeno /= mcd;
        newNum  /= mcd;

        return new Fraccion(newNum, newDeno);
    }


    int mcd (int n1, int n2) {
        int r;
        int a = Math.abs(n1);
        int b = Math.abs(n2);

        do {
            r = a % b;
            a = b;
            b = r;
        } while (r != 0);

        return a; //Algoritmo de Euclides
    }
}
