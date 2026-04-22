import java.util.regex.*;

public class UC11_Regex {
    public static void main(String[] args) {
        String trainId = "TRN-1234";
        String cargo = "PET-AB";

        System.out.println(trainId.matches("TRN-\\d{4}"));
        System.out.println(cargo.matches("PET-[A-Z]{2}"));
    }
}
