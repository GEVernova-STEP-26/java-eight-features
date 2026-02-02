package p3;
import java.time.Duration;
import java.time.ZoneId;

public class ZonedDateTime {
    public static void main(String[] args) {

        java.time.ZonedDateTime utcTime = java.time.ZonedDateTime.now(ZoneId.of("UTC"));
        //convert UTC time to system default time zone
        java.time.ZonedDateTime localTime =
                utcTime.withZoneSameInstant(ZoneId.systemDefault());
        //calculate the difference
        Duration duration = Duration.between(
                utcTime.toLocalTime(),
                localTime.toLocalTime()
        );

        long hours = duration.toHours();
        long minutes = Math.abs(duration.toMinutes() % 60);

        System.out.println("UTC Time   : " + utcTime.toLocalTime());
        System.out.println("Local Time : " + localTime.toLocalTime());
        System.out.println("Difference : " + hours + " hours " + minutes + " minutes");
    }
}