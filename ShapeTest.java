
package shapetest;

public class ShapeTest {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Circle(),
            new Square(),
            new Triangle()
        };

        for (Shape shape : shapes) {
            shape.draw();  // Polymorphism: calls overridden method depending on object type
        }
    }
}
