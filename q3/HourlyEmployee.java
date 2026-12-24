package q3;

public class HourlyEmployee extends Employee{
    private final double hourlyRate;
    private final double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0.0);
        if (hourlyRate < 0 || hoursWorked < 0) {
            throw new IllegalArgumentException("Rate and hours must be non-negative.");
        }
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }

    @Override
    public double calculatePay() {
        double regularHours = Math.min(hoursWorked, 160.0);
        double overtimeHours = Math.max(0.0, hoursWorked - 160.0);
        return (regularHours * hourlyRate) + (overtimeHours * hourlyRate * 1.5);
    }
}
