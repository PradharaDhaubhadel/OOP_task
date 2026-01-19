package Week11;


/**
 * Write a description of class BikeDelivery here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BikeDelivery extends Delivery
{
    private static final double PER_KM_CHARGE = 30;
    private static final double MIN_PER_KM = 2;
    public BikeDelivery(int id, double distance, String pickup, String drop)
    {
        super(id, distance,pickup,drop);
    }
    
    @Override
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
    
}