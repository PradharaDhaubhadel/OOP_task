package Week10;


/**
 * Write a description of class DelioveryApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DeliveryApp
{
    public static void main(String[] args)
    {
        CarDelivery c1 = new CarDelivery(101,"Abc",200);
        System.out.println(c1);
        System.out.println("total: "+ c1.calculatePayment());
        
        BikeDelivery b1 = new BikeDelivery(102,"Xyz",100);
        System.out.println(b1);
        System.out.println("total: "+ b1.calculatePayment(5));
        
    }
}