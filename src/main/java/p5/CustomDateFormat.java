package p5;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class CustomDateFormat {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter date-time (dd-MMM-yyyy HH:mm:ss): ");
        String input = sc.nextLine();

        DateTimeFormatter inputFormatter =
                DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm:ss", Locale.ENGLISH);

        DateTimeFormatter outputFormatter =
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        LocalDateTime dateTime =
                LocalDateTime.parse(input, inputFormatter);

        System.out.println("Formatted date-time: " +
                dateTime.format(outputFormatter));
    }
}
