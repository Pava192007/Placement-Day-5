
abstract class Shape {
    abstract void display();
}

class Perimeter extends Shape {
    double radius;

    Perimeter(double r) {
        radius = r;
    }

    void display() {
        System.out.println("Calculating Perimeter of Circle...");
    }

    double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}

class Area extends Shape {
    double radius;

    Area(double r) {
        radius = r;
    }

    void display() {
        System.out.println("Calculating Area of Circle...");
    }

    double getArea() {
        return Math.PI * radius * radius;
    }
}

public class CircleTest {
    public static void main(String[] args) {

        double radius = 5;

        Shape s1 = new Perimeter(radius);
        s1.display(); 
        Perimeter p = (Perimeter) s1;
        System.out.println("Perimeter of Circle: " + p.getPerimeter());

        System.out.println();

        Shape s2 = new Area(radius);
        s2.display(); 
        Area a = (Area) s2;
        System.out.println("Area of Circle: " + a.getArea());
    }
}
