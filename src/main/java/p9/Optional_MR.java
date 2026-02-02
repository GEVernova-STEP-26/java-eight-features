package p9;
import java.util.Optional;
import java.util.Scanner;

public class Optional_MR {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        Optional.ofNullable(input)
                .map(String::toUpperCase)
                .ifPresent(System.out::println);
    }
}
