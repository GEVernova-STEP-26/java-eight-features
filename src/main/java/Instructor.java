public class Instructor {

    String id;
    String name;

    Instructor(String id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Instructor{id='" + id + "', name='" + name + "'}";
    }
}
