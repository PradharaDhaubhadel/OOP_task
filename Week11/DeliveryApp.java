package Week11;


/**
 * Write a description of class DeliveryApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DeliveryApp
{
    public static void main(String[] args)
    {
        Delivery d1 = new CarDelivery(101,12,"Kathmandu","Bhaktapur");
        System.out.println(d1.calculateCharge());
        /*
        CarDelivery d2 = new CarDelivery(101,12,"Kathmandu","Bhaktapur");
        d2.display();
        */
       
        Delivery d3 = new BikeDelivery(102,10,"Bhaktapur","Kathmandu");
        System.out.println(d3.calculateCharge());
       
       
        
    }
}