package Week10;


/**
 * Write a description of class NormalOrder here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class NormalOrder extends Order
{
    public  NormalOrder(int orderId, String name, double amount)
    {
        super(orderId, name, amount);
    }
    
    @Override
    public double calculateFinalAmount()
    {
        return super.calculateFinalAmount() + 30;
    }
    
    public double calculateFinalAmount(double discountAmount)
    {
        return this.calculateFinalAmount() - discountAmount;
    }
}