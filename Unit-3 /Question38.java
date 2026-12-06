
import java.util.GregorianCalendar;

public class Question38 {
    public static void main(String[] args) {

        GregorianCalendar gc = new GregorianCalendar();

        System.out.println("Gregorian Calendar Information");

        System.out.println("Year: " + gc.get(GregorianCalendar.YEAR));

        System.out.println("Month: " +
            (gc.get(GregorianCalendar.MONTH) + 1));

        System.out.println("Day: " +
            gc.get(GregorianCalendar.DAY_OF_MONTH));

        System.out.println("Hour: " +
            gc.get(GregorianCalendar.HOUR));

        System.out.println("Minute: " +
            gc.get(GregorianCalendar.MINUTE));

        System.out.println("Second: " +
            gc.get(GregorianCalendar.SECOND));

        System.out.println("Leap Year: " +
            gc.isLeapYear(gc.get(GregorianCalendar.YEAR)));
    }
}
