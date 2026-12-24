package q3;
import java.util.Locale;

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Ama Mensah", "STF-001", 4500.0),
                new HourlyEmployee("Kwame Boateng", "STF-002", 30.0, 175.0),
                new CommissionEmployee("Akua Owusu", "STF-003", 2000.0, 15000.0, 0.08),
                new Intern("Kofi Mensah", "STF-004")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
            System.out.println("  Description: " + Payroll.describe(employee));
        }

        double total = Payroll.totalPayroll(staff);
        System.out.printf(Locale.US, "Total Payroll: GHS %.2f%n", total);

        Employee sample = staff[2];
        System.out.printf(
                Locale.US,
                "Bonus (10%% default) for %s: GHS %.2f%n",
                sample.getName(),
                Payroll.calculateBonus(sample)
        );
        System.out.printf(
                Locale.US,
                "Bonus (15%% custom) for %s: GHS %.2f%n",
                sample.getName(),
                Payroll.calculateBonus(sample, 15.0)
        );
    }
}
