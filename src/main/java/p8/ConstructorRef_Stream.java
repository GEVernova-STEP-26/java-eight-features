package p8;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

class Person {
    int id;

    Person(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Person{id=" + id + "}";
    }
}

public class ConstructorRef_Stream {
    public static void main(String[] args) {

        List<Person> people = new Random()
                .ints(5, 1, 100)
                .mapToObj(Person::new)
                .collect(Collectors.toList());

        people.forEach(System.out::println);
    }
}
