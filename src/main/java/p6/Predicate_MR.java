package p6;
import java.util.Arrays;
import java.util.List;

public class Predicate_MR {

    public static boolean containsA(String s) {
        return s.contains("a");
    }

    public static void main(String[] args) {

        List<String> words = Arrays.asList("apple", "dog", "cat", "ball");

        words.stream()
                .filter(Predicate_MR::containsA)
                .forEach(System.out::println);
    }
}
