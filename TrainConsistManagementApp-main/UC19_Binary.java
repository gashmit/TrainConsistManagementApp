import java.util.*;

public class UC19_Binary {
    public static void main(String[] args) {
        String[] arr = {"BG101","BG205","BG309"};
        Arrays.sort(arr);

        String key="BG205";
        int l=0,h=arr.length-1;
        boolean found=false;

        while(l<=h){
            int m=(l+h)/2;
            int cmp=key.compareTo(arr[m]);

            if(cmp==0){ found=true; break; }
            else if(cmp>0) l=m+1;
            else h=m-1;
        }

        System.out.println(found);
    }
}
