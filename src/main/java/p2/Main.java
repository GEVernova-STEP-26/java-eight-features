package p2;
import java.util.Arrays;
import java.util.List;

class Person {
    private String name;

    Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

public class Main {
    public static void main(String[] args) {

        List<Person> people = Arrays.asList(
                new Person("Hrudaya"),
                new Person("Dhana"),
                new Person("Saptadipa")
        );

        people.stream()
                .map(Person::getName)
                .forEach(System.out::println);
    }
}
