package q2;
import java.util.Locale;

public class Vehicle {
    private final String registrationNumber;
    private  final int capacity;
    protected  double baseFare;
    private static final double RATE_PER_KM = 1.50;


    public Vehicle(String registrationNumber, int capacity, double baseFare){
        if (registrationNumber == null){
            throw new IllegalArgumentException("Registration number can not be blank");
        }
        if (capacity<= 0){
            throw  new IllegalArgumentException("Capacity must be more than 0");
        }
        if (baseFare <= 0){
            throw  new IllegalArgumentException("Base fare must be more than 0");
        }
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public final String getRegistrationNumber(){
        return registrationNumber;
    }
    public final int getCapacity(){
        return capacity;
    }
    public double calculateFare(double km){
        return baseFare + RATE_PER_KM;
    }
    public String getDetails(){
        return String.format(Locale.US, "Reg: %s | Capacity: %d", registrationNumber, capacity);
    }
}
