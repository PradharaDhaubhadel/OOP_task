package Week11;


/**
 * Write a description of class Delivery here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public abstract class Delivery implements Notifications
{
    private int orderID;
    private double distanceInKm;
    private String pickUpLocation;
    private String dropOfLocation;
    
    public Delivery(int id, double distance, String pickup, String drop)
    {
        this.orderID = id;
        this.distanceInKm = distance;
        this.pickUpLocation = pickup;
        this.dropOfLocation = drop;
    }
    
    public int getOrderId(){
        return this.orderID;
    }
    public double getDistance(){
        return this.distanceInKm;
    }
    public String getPickUpLocation(){
        return this.pickUpLocation;
    }
    public String getDropOfLocation(){
        return this.dropOfLocation;
    }
    
    public abstract double calculateCharge();
    public abstract double estimatedTimeTaken();
}