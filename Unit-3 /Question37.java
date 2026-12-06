
import java.util.Calendar;
import java.text.SimpleDateFormat;

public class Question37 {
    public static void main(String[] args) {

        Calendar cal = Calendar.getInstance();

        SimpleDateFormat sdf =
            new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");

        System.out.println("Current Date and Time: " + sdf.format(cal.getTime()));

        cal.add(Calendar.DAY_OF_MONTH, 5);
        System.out.println("After Adding 5 Days: " + sdf.format(cal.getTime()));

        cal.add(Calendar.MONTH, 2);
        System.out.println("After Adding 2 Months: " + sdf.format(cal.getTime()));

        cal.add(Calendar.DAY_OF_MONTH, -3);
        System.out.println("After Subtracting 3 Days: " + sdf.format(cal.getTime()));

        cal.add(Calendar.MONTH, -1);
        System.out.println("After Subtracting 1 Month: " + sdf.format(cal.getTime()));
    }
}
