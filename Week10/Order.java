package Week10;


/**
 * Write a description of class Order here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Order
{
    private int orderId;
    private String customerName;
    private double amount;
    
    public Order(int orderId, String name, double amount)
    {
        this.orderId = orderId;
        this.customerName = name;
        this.amount = amount;
    }
    
    public void setorderId(int orderId)
    {
        this.orderId = orderId;
    }
    public int getorderId()
    {
        return this.orderId;
    }
    
    public void setcustomerName(String customerName)
    {
        this.customerName = customerName;
    }
    public String getcustomerName()
    {
        return this.customerName;
    }
    
    public void setamount(double amount)
    {
        this.amount = amount;
    }
    public double getamount()
    {
        return this.amount;
    }
    
    @Override
    public String toString()
    {
        return "Details --> OrderId: "+getorderId() + ", Name: "+getcustomerName()+", Amount: "+getamount();
    }
    
    public double calculateFinalAmount()
    {
        return this.amount;
    }
    
    

}