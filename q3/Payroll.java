package q3;
import java.util.Locale;

public class Payroll{
    public static double totalPayroll(Employee[] staff) {
        if (staff == null) {
            return 0.0;
        }
        double total = 0.0;
        for (Employee employee : staff) {
            if (employee != null) {
                total += employee.calculatePay();
            }
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100.0);
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return String.format(
                    Locale.US,
                    "%s worked %.1f hours.",
                    h.getName(),
                    h.getHoursWorked()
            );
        }
        if (e instanceof CommissionEmployee c) {
            return String.format(
                    Locale.US,
                    "%s recorded GHS %.2f in sales.",
                    c.getName(),
                    c.getSalesTotal()
            );
        }
        return String.format(Locale.US, "%s is on a fixed amount.", e.getName());
    }
}
