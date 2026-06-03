import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LambdaExample {
    public static void main(String[] args) {

        List<String> names = new ArrayList<>();

        names.add("Rishi");
        names.add("Anitha");
        names.add("Anu");
        names.add("Bhanu");
        Collections.sort(names, (a, b) -> a.compareTo(b));

        System.out.println("Sorted Names:");

        for (String name : names) {
            System.out.println(name);
        }
    }
}