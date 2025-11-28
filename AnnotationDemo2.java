class OldClass {

    @Deprecated
    void oldMethod() {
        System.out.println("This is a deprecated method.");
    }
}

class NewClass {
    void newMethod() {
        System.out.println("This is the updated method.");
    }
}

public class AnnotationDemo2 {
    public static void main(String[] args) {
        OldClass o = new OldClass();
        o.oldMethod();     
    }
}
