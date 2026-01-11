package Week10;


/**
 * Write a description of class Doctor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Doctor extends Person
{
    private String specialization;
    private double consultationFee;
    
    public Doctor(int Id, String Name, String specialization, double consultationFee)
    {
        super(Id, Name);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }
    
    @Override
    public double calculateSalary()
    {
        double baseFee = super.calculateSalary();
        double normalPayment = baseFee + (this.consultationFee * 30);
        return normalPayment;
    }
    
    //method overloading
    public double calculateSalary(int emergencyCase)
    {
        double normalPay = this.calculateSalary();
        double perEmergencyCharge = 1000;
        double emergencyBonus = perEmergencyCharge * emergencyCase;
        return normalPay + emergencyBonus;
    }
}