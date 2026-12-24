package q3;

public class Intern extends Employee{
    public static final double fixedStipend = 1200.00;

    public Intern(String name, String staffID){
        super(name, staffID, fixedStipend);

    }

    @Override
    public String getRole(){
        return "Intern";
    }
}
