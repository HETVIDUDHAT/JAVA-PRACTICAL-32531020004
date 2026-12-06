
import java.util.Date;
import java.text.SimpleDateFormat;

public class Question35 {
    public static void main(String[] args) {

        Date date = new Date();

        SimpleDateFormat format1 =
            new SimpleDateFormat("dd-MM-yyyy");

        SimpleDateFormat format2 =
            new SimpleDateFormat("dd/MM/yyyy");

        SimpleDateFormat format3 =
            new SimpleDateFormat("EEEE, MMMM dd, yyyy");

        SimpleDateFormat format4 =
            new SimpleDateFormat("dd-MMM-yyyy");

        System.out.println("Date Format 1: " + format1.format(date));
        System.out.println("Date Format 2: " + format2.format(date));
        System.out.println("Date Format 3: " + format3.format(date));
        System.out.println("Date Format 4: " + format4.format(date));
    }
}
