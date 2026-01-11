package Week10;


/**
 * Write a description of class CarDelivery here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CarDelivery extends DeliveryPartner
{
    public CarDelivery(int partnerId, String Name, double basePay)
    {
        super(partnerId, Name, basePay);
    }
    
    @Override
    public double calculatePayment()
    {
        double payment = super.calculatePayment()+5000;
        return payment;
    }
    
    public double calculatePayment(int extraOrders)
    {
        double pay = this.calculatePayment() + extraOrders * 100;
        return pay;
    }
    
}