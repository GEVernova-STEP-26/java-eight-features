package p6;

import java.time.Duration;

public class Instant {
    public static void main(String[] args) {

        java.time.Instant start = java.time.Instant.now();

        long sum = 0;
        for (int i = 0; i < 1_000_000; i++) {
            sum += i;
        }

        java.time.Instant end = java.time.Instant.now();
        Duration duration = Duration.between(start, end);

        System.out.println("Execution time:");
        System.out.println(duration.getSeconds() + " seconds " + duration.toMillis() + " milliseconds");

    }
}
