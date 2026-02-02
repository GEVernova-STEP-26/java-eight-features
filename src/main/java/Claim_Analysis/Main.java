package Claim_Analysis;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.*;

public class Main {

    public static void main(String[] args) {

        List<Claim> claims = Arrays.asList(
                new Claim(1, "P1", 7000,LocalDate.of(2024, 1, 10), "Approved"),
                new Claim(2, "P1", 6000,LocalDate.of(2023, 1, 10), "NotApproved"),
                new Claim(3, "P1", 6000,LocalDate.of(2023, 1, 10), "Approved"),
                new Claim(4, "P2", 12000,LocalDate.of(2022, 1, 10), "Approved")
        );

        Map<String, Double> totalByPolicy =
                claims.stream()
                        .filter(c -> c.getStatus().equals("Approved"))
                        .filter(c -> c.getClaimAmount() > 5000)
                        .collect(Collectors.groupingBy(
                                Claim::getPolicyNumber,
                                Collectors.summingDouble(Claim::getClaimAmount)
                        ));

        totalByPolicy.entrySet()
                .stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(3)
                .forEach(System.out::println);
    }
}
