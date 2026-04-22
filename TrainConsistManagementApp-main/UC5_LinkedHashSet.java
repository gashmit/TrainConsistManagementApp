import java.util.*;

public class UC5_LinkedHashSet {
    public static void main(String[] args) {
        Set<String> train = new LinkedHashSet<>();

        train.add("Engine");
        train.add("Sleeper");
        train.add("Cargo");
        train.add("Guard");
        train.add("Sleeper"); // duplicate ignored

        System.out.println("Ordered Unique Train: " + train);
    }
}
