//import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        int[] date1 = reformatDate("01/12/2024");
        int[] date2 = reformatDate("13/05/2014");
        int[] date3 = reformatDate("19/01/1999");

        printDate(date1);
        printDate(date2);
        printDate(date3);
    }

    static int[] reformatDate (String date) {
        String[] dateAr = date.split("/");
        int day   = Integer.parseInt(dateAr[0]);
        int month = Integer.parseInt(dateAr[1]);
        int year  = Integer.parseInt(dateAr[2]);
        return new int[] {day, month, year};
    }

    static void printDate (int[] arg) {
        int day   = arg[0];
        int month = arg[1];
        int year  = arg[2];
        System.out.printf("Día-> %2d\tMes-> %2d\tAño-> %4d", day, month, year);
        System.out.println();
    }
}
