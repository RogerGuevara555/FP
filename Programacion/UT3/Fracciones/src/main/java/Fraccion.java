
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


    public Fraccion sumar (Fraccion sustraendo) {

        int numerador2 = sustraendo.getNumerador();
        int denominador2 = sustraendo.getDenominador();

        float resultado = (float) this.numerador  /this.denominador +
                          (float)      numerador2 /     denominador2;

        int newDeno = this.denominador * denominador2;
        int newNum = (int) resultado * newDeno;
        newDeno /= mcd(newNum, newDeno);
        newNum  /= mcd(newNum, newDeno);

        return new Fraccion(newNum, newDeno);
    }

    public Fraccion restar (Fraccion sustraendo) {

        int numerador2 = sustraendo.getNumerador();
        int denominador2 = sustraendo.getDenominador();

        float resultado = (float) this.numerador  /this.denominador -
                          (float)      numerador2 /     denominador2;

        int newDeno = this.denominador * denominador2;
        int newNum = (int) resultado * newDeno;
        newDeno /= mcd(newNum, newDeno);
        newNum  /= mcd(newNum, newDeno);

        return new Fraccion(newNum, newDeno);
    }

    public Fraccion multiplicar (Fraccion factor) {

        int numerador2 = factor.getNumerador();
        int denominador2 = factor.getDenominador();

        int newNum = numerador * numerador2;
        int newDeno = denominador * denominador2;
        newDeno /= mcd(newNum, newDeno);
        newNum  /= mcd(newNum, newDeno);

        return new Fraccion(newNum, newDeno);
    }

    public Fraccion dividir (Fraccion divisor) {

        int numerador2 = divisor.getNumerador();
        int denominador2 = divisor.getDenominador();

        int newNum = numerador * denominador2;
        int newDeno = denominador * numerador2;
        newDeno /= mcd(newNum, newDeno);
        newNum  /= mcd(newNum, newDeno);

        return new Fraccion(newNum, newDeno);
    }


    int mcd (int n1, int n2) {}
}
