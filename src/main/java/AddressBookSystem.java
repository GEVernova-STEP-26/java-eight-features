import java.util.*;
import java.util.stream.Collectors;

public class AddressBookSystem {

    private Map<String, AddressBook> addressBooks = new HashMap<>();
    public void addAddressBook(String name) {
        addressBooks.putIfAbsent(name, new AddressBook(name));
    }

    public AddressBook getAddressBook(String name) {
        return addressBooks.get(name);
    }
    public List<Person> searchByCity(String city) {
        return addressBooks.values().stream()
                .flatMap(book -> book.getPersons().stream())
                .filter(p -> p.getCity().equalsIgnoreCase(city))
                .collect(Collectors.toList());
    }

    public List<Person> searchByState(String state) {
        return addressBooks.values().stream()
                .flatMap(book -> book.getPersons().stream())
                .filter(p -> p.getState().equalsIgnoreCase(state))
                .collect(Collectors.toList());
    }
    public Map<String, List<Person>> viewByCity() {
        return addressBooks.values().stream()
                .flatMap(book -> book.getPersons().stream())
                .collect(Collectors.groupingBy(Person::getCity));
    }

    public Map<String, List<Person>> viewByState() {
        return addressBooks.values().stream()
                .flatMap(book -> book.getPersons().stream())
                .collect(Collectors.groupingBy(Person::getState));
    }
    public Map<String, Long> countByCity() {
        return addressBooks.values().stream()
                .flatMap(book -> book.getPersons().stream())
                .collect(Collectors.groupingBy(Person::getCity, Collectors.counting()));
    }

    public Map<String, Long> countByState() {
        return addressBooks.values().stream()
                .flatMap(book -> book.getPersons().stream())
                .collect(Collectors.groupingBy(Person::getState, Collectors.counting()));
    }
}
