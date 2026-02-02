package p10;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class BirthDayCountdown {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter birthday (yyyy-MM-dd): ");
        LocalDate birthday = LocalDate.parse(sc.nextLine());

        LocalDate today = LocalDate.now();
        LocalDate nextBirthday = birthday.withYear(today.getYear());

        if (!nextBirthday.isAfter(today)) {
            nextBirthday = nextBirthday.plusYears(1);
        }

        long daysRemaining =
                ChronoUnit.DAYS.between(today, nextBirthday);

        System.out.println("Days remaining until next birthday: " + daysRemaining);
    }
}
