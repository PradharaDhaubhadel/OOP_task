package Week10;


/**
 * Write a description of class DeliveryPartner here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DeliveryPartner
{
    private int partnerId;
    private String Name;
    private double basePay;
    
    public DeliveryPartner(int partnerId, String Name, double basePay)
    {
        this.partnerId = partnerId;
        this.Name = Name;
        this.basePay = basePay;
    }
    
    public void setpartnerId(int partnerId)
    {
        this.partnerId = partnerId;
    }
    public int getpartnerId()
    {
        return this.partnerId;
    }
    public void setName(String Name)
    {
        this.Name = Name;
    }
    public String getName()
    {
        return this.Name;
    }
    public void setbasePay(double basePay)
    {
        this.basePay = basePay;
    }
    public double getbasePay()
    {
        return this.basePay;
    }
    public double calculatePayment()
    {
        return 10000;
    }
    
    @Override
    public String toString()
    {
        return "Partner details --> Partner id: "+getpartnerId() +",Partner Name: "+getName() +",Base Pay; "+getbasePay();
    }
}