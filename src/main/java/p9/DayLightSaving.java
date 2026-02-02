package p9;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class DayLightSaving {
    public static void main(String[] args) {

        ZoneId zoneId = ZoneId.systemDefault();
        ZonedDateTime now = ZonedDateTime.now(zoneId);

        boolean isDST =
                zoneId.getRules().isDaylightSavings(now.toInstant());

        System.out.println("Time Zone: " + zoneId);

        if (isDST) {
            System.out.println("Daylight Saving Time is ACTIVE");
        } else {
            System.out.println("Daylight Saving Time is NOT active");
        }
    }
}
