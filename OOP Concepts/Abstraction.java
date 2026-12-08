public class Abstraction {

    static abstract class Shape {
        abstract double area();

        void show() {
            System.out.println("Area: " + area());
        }
    }

    static class Circle extends Shape {
        double area() {
            return Math.PI * 5 * 5;
        }
    }

    static class Square extends Shape {
        double area() {
            return 4 * 4;
        }
    }

    public static void main(String[] args) {
        new Circle().show();
        new Square().show();
    }
}
