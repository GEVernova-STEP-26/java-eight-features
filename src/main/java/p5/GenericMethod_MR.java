package p5;
import java.util.Arrays;
import java.util.List;

public class GenericMethod_MR {

    public static <T extends Comparable<T>> T findMax(List<T> list) {
        return list.stream().max(Comparable::compareTo).get();
    }

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10, 40, 30, 20);
        System.out.println("Max value: " + findMax(numbers));
    }
}
