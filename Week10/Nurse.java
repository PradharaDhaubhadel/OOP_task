package Week10;


/**
 * Write a description of class Nurse here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Nurse extends Person
{
    private String Shift;
    private double extraAllowance;
    
    public Nurse(int Id, String Name, String Shift, double extraAllowance)
    {
        super(Id, Name);
        this.Shift = Shift;
        this.extraAllowance = extraAllowance;
    }
    
    @Override
    public double calculateSalary()
    {
        double baseFee = super.calculateSalary();
        double normalPayment = baseFee + this.extraAllowance;
        return normalPayment;
    }
}