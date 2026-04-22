public class UC18_Linear {
    public static void main(String[] args) {
        String[] arr = {"BG101","BG205","BG309"};

        String key = "BG309";
        boolean found=false;

        for(String s:arr){
            if(s.equals(key)){ found=true; break; }
        }

        System.out.println(found);
    }
}
