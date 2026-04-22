import java.util.*;

public class UC13_Performance {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<100000;i++) list.add(i);

        long t1 = System.nanoTime();
        for(int x:list) if(x>50000){}
        long t2 = System.nanoTime();

        long t3 = System.nanoTime();
        list.stream().filter(x->x>50000).toList();
        long t4 = System.nanoTime();

        System.out.println("Loop: " + (t2-t1));
        System.out.println("Stream: " + (t4-t3));
    }
}
