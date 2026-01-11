package Week10;


/**
 * Write a description of class PremiumOrder here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PremiumOrder extends Order
{
    public  PremiumOrder(int orderId, String name, double amount)
    {
        super(orderId, name, amount);
    }
    
    @Override
    public double calculateFinalAmount()
    {
        return super.calculateFinalAmount() + 50;
    }
    
    public double calculateFinalAmount(double discountAmount)
    {
        return this.calculateFinalAmount() - discountAmount;
    }
}