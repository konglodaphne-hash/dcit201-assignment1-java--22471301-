package q2;
import java.util.Locale;

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
                new Trotro("GR-1234-24", 15, 5.00, "Circle - Madina"),
                new Taxi("GW-4321-24", 10.00, true),
                new IntercityBus("GT-7788-24", 49, 45.00, "STC"),
                new VipBus("GR-9900-24", 36, 70.00, "VIP Jeoun", true)
        };

        double tripKm = 20.0;
        for (Vehicle vehicle : fleet) {
            double fare = vehicle.calculateFare(tripKm);
            System.out.printf(Locale.US, "%s | 20km Fare: GHS %.2f%n", vehicle.getDetails(), fare);
        }

    }
}
