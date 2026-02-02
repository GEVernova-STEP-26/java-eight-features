package p4;

import java.time.LocalDate;

public class TemporalAdjusters {
    public static void main(String[] args) {

        LocalDate today = LocalDate.now();
        //finding first and last day of the current month
        LocalDate firstDay = today.with(java.time.temporal.TemporalAdjusters.firstDayOfMonth());
        LocalDate lastDay = today.with(java.time.temporal.TemporalAdjusters.lastDayOfMonth());

        System.out.println("First day of month: " + firstDay);
        System.out.println("Last day of month : " + lastDay);
    }
}