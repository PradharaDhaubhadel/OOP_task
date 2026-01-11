package Week10;


/**
 * Write a description of class BikeDelivery here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BikeDelivery extends DeliveryPartner
{
    public BikeDelivery(int partnerId, String Name, double basePay)
    {
        super(partnerId, Name, basePay);
    }
    
    @Override
    public double calculatePayment()
    {
        double payment = super.calculatePayment()+ 2000;
        return payment;
    }
    
    public double calculatePayment(int extraOrders)
    {
        double pay = this.calculatePayment() + extraOrders* 60;
        return pay;
    }
    
}