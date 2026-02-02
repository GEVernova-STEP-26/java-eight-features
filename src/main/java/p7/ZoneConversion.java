package p7;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ZoneConversion {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter date-time (yyyy-MM-dd HH:mm:ss): ");
        String dateTimeInput = sc.nextLine();

        System.out.print("Enter source zone (e.g. Asia/Kolkata: ");
        String sourceZone = sc.nextLine();

        System.out.print("Enter target zone (e.g. America/Chicago): ");
        String targetZone = sc.nextLine();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        LocalDateTime localDateTime =
                LocalDateTime.parse(dateTimeInput, formatter);

        ZonedDateTime sourceTime =
                localDateTime.atZone(ZoneId.of(sourceZone));

        ZonedDateTime targetTime =
                sourceTime.withZoneSameInstant(ZoneId.of(targetZone));

        System.out.println("Converted Time: " + targetTime);
    }
}
