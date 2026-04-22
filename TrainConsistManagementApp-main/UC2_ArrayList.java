import java.util.*;

public class UC2_ArrayList {
    public static void main(String[] args) {
        List<String> bogies = new ArrayList<>();

        bogies.add("Sleeper");
        bogies.add("AC Chair");
        bogies.add("First Class");

        System.out.println("After add: " + bogies);

        bogies.remove("AC Chair");
        System.out.println("After remove: " + bogies);

        System.out.println("Sleeper exists? " + bogies.contains("Sleeper"));
    }
}
