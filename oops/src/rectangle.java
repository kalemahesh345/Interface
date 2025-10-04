
class Rectangle {
    // Attributes
    double width;
    double height;
    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    double calculateArea() {
        return width * height;
    }
    double calculatePerimeter() {
        return 2 * (width + height);
    }
}
public class rectangle {
    public static void main(String[] args) {

        Rectangle rect = new Rectangle(5.0, 3.0);

        System.out.println("Rectangle Details:");
        System.out.println("Width: " + rect.width);
        System.out.println("Height: " + rect.height);
        System.out.println("Area: " + rect.calculateArea());
        System.out.println("Perimeter: " + rect.calculatePerimeter());
    }
}

