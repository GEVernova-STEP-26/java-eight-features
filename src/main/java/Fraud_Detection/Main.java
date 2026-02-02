package Fraud_Detection;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        List<Transaction> transactions = Arrays.asList(
                new Transaction(2, "POL1001", 20000, LocalDate.of(2024, 1, 5), true),
                new Transaction(3, "POL1002", 60000, LocalDate.of(2024, 2, 10), true),
                new Transaction(4, "POL1003", 8000,  LocalDate.of(2024, 2, 15), true),
                new Transaction(5, "POL1001", 500000,  LocalDate.of(2024, 3, 1), true)
        );

        Map<String, List<Transaction>> groupedByPolicy =
                transactions.stream()
                        .filter(Transaction::getFraudulent)
                        .filter(t -> t.getAmount() > 10000)
                        .collect(Collectors.groupingBy(Transaction::getPolicyNumber));

        groupedByPolicy.forEach((policy, txnList) -> {

            long fraudCount = txnList.size();
            double totalFraudAmount =
                    txnList.stream().mapToDouble(Transaction::getAmount).sum();

            if (fraudCount > 5 || totalFraudAmount > 50000) {
                System.out.println("ALERT GENERATED for Policy: " + policy);
                System.out.println("Fraud Count: " + fraudCount);
                System.out.println("Total Fraud Amount: " + totalFraudAmount);
            }
        });
    }
}
