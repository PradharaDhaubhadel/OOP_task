package Week11;


/**
 * Write a description of class CarDelivery here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CarDelivery extends Delivery
{
    //constant or fixed
    private static final double PER_KM_CHARGE = 40;
    private static final double MIN_PER_KM = 5;
    public CarDelivery(int id, double distance, String pickup, String drop)
    {
        super(id, distance,pickup,drop);
    }
    
    @Override // either this or make class abstract , no abstract as we need object for car
    public double calculateCharge()
    {
        return super.getDistance() * PER_KM_CHARGE;
    }
    
    @Override
    public double estimatedTimeTaken()
    {
        return super.getDistance() * MIN_PER_KM;
    }
    
    @Override
    public void notify(String message)
    {
        System.out.println(message);
    }
    /*
    public void display()
    {
        System.out.println("car");
    }
    */
}