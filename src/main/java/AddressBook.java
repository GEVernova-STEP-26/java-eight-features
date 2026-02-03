import java.util.*;
import java.util.stream.Collectors;

public class AddressBook {

    private String name;
    private List<Person> persons = new ArrayList<>();

    public AddressBook(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public boolean addPerson(Person person) {
        if (persons.contains(person)) {
            return false;
        }
        persons.add(person);
        return true;
    }
    public boolean editPerson(String firstName, String lastName, Person updatedPerson) {
        for (int i = 0; i < persons.size(); i++) {
            Person p = persons.get(i);
            if (p.getFirstName().equalsIgnoreCase(firstName) &&
                    p.getLastName().equalsIgnoreCase(lastName)) {

                persons.set(i, updatedPerson);
                return true;
            }
        }
        return false;
    }
    public boolean deletePerson(String firstName, String lastName) {
        return persons.removeIf(p ->
                p.getFirstName().equalsIgnoreCase(firstName) &&
                        p.getLastName().equalsIgnoreCase(lastName));
    }

    public List<Person> getPersons() {
        return persons;
    }
    public List<Person> sortByName() {
        return persons.stream()
                .sorted(Comparator.comparing(Person::getFirstName)
                        .thenComparing(Person::getLastName))
                .collect(Collectors.toList());
    }
    public List<Person> sortByCity() {
        return persons.stream()
                .sorted(Comparator.comparing(Person::getCity))
                .collect(Collectors.toList());
    }

    public List<Person> sortByState() {
        return persons.stream()
                .sorted(Comparator.comparing(Person::getState))
                .collect(Collectors.toList());
    }
    public List<Person> sortByZip() {
        return persons.stream()
                .sorted(Comparator.comparing(Person::getZip))
                .collect(Collectors.toList());
    }
}