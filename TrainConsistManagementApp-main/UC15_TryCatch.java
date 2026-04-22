class CargoSafetyException extends RuntimeException {
    CargoSafetyException(String m){ super(m); }
}

public class UC15_TryCatch {
    public static void main(String[] args) {
        try {
            throw new CargoSafetyException("Unsafe cargo");
        } catch(Exception e){
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Done");
        }
    }
}
