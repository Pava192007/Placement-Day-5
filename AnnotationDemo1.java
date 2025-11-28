class Parent {
    void display() {
        System.out.println("Parent Display");
    }
}

class Child extends Parent {

    @Override
    void display() {
        System.out.println("Child Display (Overridden)");
    }
}

public class AnnotationDemo1 {
    public static void main(String[] args) {
        Parent p = new Child();
        p.display();
    }
}
