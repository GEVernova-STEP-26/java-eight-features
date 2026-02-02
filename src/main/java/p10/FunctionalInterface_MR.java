package p10;
@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}

public class FunctionalInterface_MR {

    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static int divide(int a, int b) {
        return a / b;
    }

    public static void main(String[] args) {

        Calculator add = FunctionalInterface_MR::add;
        Calculator sub = FunctionalInterface_MR::subtract;
        Calculator mul = FunctionalInterface_MR::multiply;
        Calculator div = FunctionalInterface_MR::divide;

        System.out.println("Add: " + add.calculate(2, 3));
        System.out.println("Subtract: " + sub.calculate(2, 3));
        System.out.println("Multiply: " + mul.calculate(2, 3));
        System.out.println("Divide: " + div.calculate(2, 3));
    }
}
