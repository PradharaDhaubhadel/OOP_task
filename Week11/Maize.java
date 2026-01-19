package Week11;


/**
 * Write a description of class Maize here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Maize extends Crop implements Transportable
{
    public Maize(String name, String season, double area){
        super(name,season,area);
    }
    @Override
    public String calculateWaterRequirement()
    {
        return "low water requirement";
    }
    @Override
    public double calculateYield()
    {
        return getlandArea() * 30;
        //30 is kg of crop produced
    }
    @Override
    public double calculateTransportationCost(){
        return calculateYield() * 150;
    }
    @Override
    public String getTransportMethod() {
        return "Truck";
    }
}