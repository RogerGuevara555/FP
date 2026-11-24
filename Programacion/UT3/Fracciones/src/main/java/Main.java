import classes.Fraccion;

public class Main {

    public static void main(String[] args) {
        
        Fraccion fr1 = new Fraccion(1, 3);
        Fraccion fr2 = new Fraccion(2, 3);
        Fraccion fr3 = new Fraccion(3, 4);
    
        prtln( fr1.sum(fr2).toString() );
        prtln( fr1.sum(fr3).toString() );
        prtln( fr1.res(fr3).toString() );
        prtln( fr1.mul(fr3).toString() );
        prtln( fr1.div(fr1).toString() );
        prtln( fr2.div(fr1).toString() );
    }

    static void prtln (String arg) {System.out.println(arg);}
}
