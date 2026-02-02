package p7;
import java.util.Arrays;
import java.util.List;

public class StreamOp_MR {
    public static void main(String[] args) {

        List<String> words = Arrays.asList("java", "stream", "method");

        words.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);
    }
}
