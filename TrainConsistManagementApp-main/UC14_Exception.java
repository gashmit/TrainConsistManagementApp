class InvalidCapacityException extends Exception {
    InvalidCapacityException(String msg){ super(msg); }
}

class Passenger {
    Passenger(int c) throws InvalidCapacityException {
        if(c<=0) throw new InvalidCapacityException("Invalid capacity");
    }
}

public class UC14_Exception {
    public static void main(String[] args) {
        try {
            new Passenger(-5);
        } catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}
