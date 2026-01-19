package Week11;


/**
 * Write a description of class Wheat here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Wheat extends Crop implements Transportable
{
    public Wheat(String name, String season, double area){
        super(name,season,area);
    }
    @Override
    public String calculateWaterRequirement()
    {
        return "moderate water requirement";
    }
    @Override
    public double calculateYield()
    {
        return getlandArea() * 35;
        //35 is kg of crop produced
    }
    @Override
    public double calculateTransportationCost(){
        return calculateYield() *(180+10);
        // 10 added because of road
    }
    @Override
    public String getTransportMethod() {
        return "Truck";
    }
    }
