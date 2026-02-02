package p1;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class LocalDatePeriod {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter start date (yyyy-MM-dd): ");
        LocalDate startDate = LocalDate.parse(sc.nextLine());

        System.out.print("Enter end date (yyyy-MM-dd): ");
        LocalDate endDate = LocalDate.parse(sc.nextLine());
        //calculates period between two dates
        Period period = Period.between(startDate, endDate);

        System.out.println("Period between dates:");
        System.out.println(period.getYears() + " years, "
                + period.getMonths() + " months, "
                + period.getDays() + " days");
    }
}
