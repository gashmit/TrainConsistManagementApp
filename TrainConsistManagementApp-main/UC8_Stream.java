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
        return name + "(" + capacity + ")";
    }
}

public class UC8_Stream {
    public static void main(String[] args) {
        List<Bogie> list = Arrays.asList(
            new Bogie("Sleeper", 72),
            new Bogie("AC Chair", 56),
            new Bogie("First Class", 24)
        );

        List<Bogie> result = list.stream()
                .filter(b -> b.capacity > 60)
                .toList();

        System.out.println(result);
    }
}
