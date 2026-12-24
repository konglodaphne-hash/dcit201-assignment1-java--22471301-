package q3;
import java.util.Locale;

public class Employee {
    private final String name;
    private final String staffID;
    private final double monthlySalary;

    public Employee(String name, String staffID, double monthlySalary){
        this.name = name;
        this.staffID = staffID;
        this.monthlySalary = monthlySalary;

    }

    public String getName() {
        return name;
    }

    public String getStaffID() {
        return staffID;
    }

    public String getRole(){
        return "SALARIED";
    }

    public double calculatePay(){
        return monthlySalary;
    }
    @Override
    public String toString() {
        return String.format(
                Locale.US,
                "[%s] %s (%s) - Pay: GHS %.2f",
                getStaffID(),
                getName(),
                getRole(),
                calculatePay()
        );
    }
}
