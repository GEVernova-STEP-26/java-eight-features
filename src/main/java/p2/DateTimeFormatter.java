package p2;

import java.time.LocalDate;
import java.util.Scanner;

public class DateTimeFormatter {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter date (yyyy-MM-dd): ");
        String input = sc.nextLine();
        //formatter for parsing input date
        java.time.format.DateTimeFormatter inputFormatter =
                java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd");
        //formatter for displaying date in required format
        java.time.format.DateTimeFormatter outputFormatter =
                java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");

        LocalDate date = LocalDate.parse(input, inputFormatter);
        System.out.println("Formatted date: " + date.format(outputFormatter));
    }
}
