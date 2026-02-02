package p1;
import java.util.Arrays;
import java.util.List;

public class Static_MR {

    public static void printSquare(int n) {
        System.out.println(n * n);
    }

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        numbers.forEach(Static_MR::printSquare);
    }
}
