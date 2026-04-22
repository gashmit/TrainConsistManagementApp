import java.util.*;
import java.util.stream.*;

class Bogie {
    String name;
    int capacity;

    Bogie(String n, int c) {
        name = n;
        capacity = c;
    }

    public String toString() {
        return name;
    }
}

public class UC9_Grouping {
    public static void main(String[] args) {
        List<Bogie> list = Arrays.asList(
            new Bogie("Sleeper", 72),
            new Bogie("Sleeper", 72),
            new Bogie("AC Chair", 56)
        );

        Map<String, List<Bogie>> grouped =
                list.stream().collect(Collectors.groupingBy(b -> b.name));

        System.out.println(grouped);
    }
}
