import java.util.*;

public class AnnotationDemo3 {

    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        List list = new ArrayList(); // Raw type warning removed
        list.add("Hello");
        list.add(10);
        System.out.println(list);
    }
}
