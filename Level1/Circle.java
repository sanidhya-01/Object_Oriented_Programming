public class Circle {
    private double radius;

    public Circle() {
        this(1.0);
    }

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }
    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    public static void main(String[] args) {
        Circle c1 = new Circle();
        System.out.println("Default Circle Radius: " + c1.getRadius());
        System.out.println("Area: " + c1.calculateArea());

        System.out.println();

        Circle c2 = new Circle(5.5);
        System.out.println("Custom Circle Radius: " + c2.getRadius());
        System.out.println("Area: " + c2.calculateArea());
    }
}
