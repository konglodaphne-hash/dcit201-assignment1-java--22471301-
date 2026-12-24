package q3;

public class CommissionEmployee extends Employee{
    private final double salesTotal;
    private  final  double commissionRate;

    public CommissionEmployee(String name, String staffID, double baseSalary, double salesTotal, double commissionRate){
        super(name, staffID, baseSalary);
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;

    }

    public double getSalesTotal() {
        return salesTotal;
    }

    @Override
    public String getRole(){
        return "Commission";
    }

    @Override
    public double calculatePay(){
        return super.calculatePay() + (salesTotal*commissionRate);
    }
}
