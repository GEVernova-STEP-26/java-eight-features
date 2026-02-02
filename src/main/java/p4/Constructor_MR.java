package p4;
interface ShapeCreator {
    Rectangle create(int length, int width);
}

class Rectangle {
    int length;
    int width;

    Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }
}

public class Constructor_MR {
    public static void main(String[] args) {

        ShapeCreator creator = Rectangle::new;
        Rectangle rect = creator.create(10, 5);

        System.out.println("Rectangle created: " +
                rect.length + " x " + rect.width);
    }
}
