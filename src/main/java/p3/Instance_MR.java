package p3;
import java.util.Arrays;
import java.util.List;

public class Instance_MR {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("Banana", "apple", "Orange", "grape");

        names.sort(String::compareToIgnoreCase);

        System.out.println(names);
    }
}
