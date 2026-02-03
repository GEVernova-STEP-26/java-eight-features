import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AddressBookSystem system = new AddressBookSystem();

        system.addAddressBook("Default");
        AddressBook currentBook = system.getAddressBook("Default");

        while (true) {
            System.out.println("Welcome to Address Book Program!!");
            System.out.println("\n--- Address Book Menu ---");
            System.out.println("1. Add Contact");
            System.out.println("2. Edit Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. Search by City");
            System.out.println("5. Search by State");
            System.out.println("6. View Count by City");
            System.out.println("7. Sort by Name");
            System.out.println("8. Sort by City");
            System.out.println("0. Exit");
            System.out.println("Enter option");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("First Name: ");
                    String fn = sc.nextLine();
                    System.out.print("Last Name: ");
                    String ln = sc.nextLine();
                    System.out.print("Address: ");
                    String addr = sc.nextLine();
                    System.out.print("City: ");
                    String city = sc.nextLine();
                    System.out.print("State: ");
                    String state = sc.nextLine();
                    System.out.print("Zip: ");
                    String zip = sc.nextLine();
                    System.out.print("Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    Person p = new Person(fn, ln, addr, city, state, zip, phone, email);
                    if (currentBook.addPerson(p))
                        System.out.println("Contact added.");
                    else
                        System.out.println("Duplicate contact found.");
                    break;

                case 2:
                    System.out.print("Enter First Name: ");
                    fn = sc.nextLine();
                    System.out.print("Enter Last Name: ");
                    ln = sc.nextLine();
                    System.out.print("New Address: ");
                    addr = sc.nextLine();
                    System.out.print("New City: ");
                    city = sc.nextLine();
                    System.out.print("New State: ");
                    state = sc.nextLine();
                    System.out.print("New Zip: ");
                    zip = sc.nextLine();
                    System.out.print("New Phone: ");
                    phone = sc.nextLine();
                    System.out.print("New Email: ");
                    email = sc.nextLine();

                    Person updated = new Person(fn, ln, addr, city, state, zip, phone, email);
                    System.out.println(currentBook.editPerson(fn, ln, updated)
                            ? "Updated successfully"
                            : "Contact not found");
                    break;

                case 3:
                    System.out.print("First Name: ");
                    fn = sc.nextLine();
                    System.out.print("Last Name: ");
                    ln = sc.nextLine();
                    System.out.println(currentBook.deletePerson(fn, ln)
                            ? "Deleted"
                            : "Contact not found");
                    break;

                case 4:
                    System.out.print("City: ");
                    city = sc.nextLine();
                    List<Person> cityResult = system.searchByCity(city);
                    cityResult.forEach(System.out::println);
                    break;

                case 5:
                    System.out.print("State: ");
                    state = sc.nextLine();
                    system.searchByState(state).forEach(System.out::println);
                    break;

                case 6:
                    Map<String, Long> count = system.countByCity();
                    count.forEach((k, v) -> System.out.println(k + " : " + v));
                    break;

                case 7:
                    currentBook.sortByName().forEach(System.out::println);
                    break;

                case 8:
                    currentBook.sortByCity().forEach(System.out::println);
                    break;

                case 0:
                    System.exit(0);
            }
        }
    }
}
