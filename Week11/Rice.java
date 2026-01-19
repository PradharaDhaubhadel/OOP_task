package Week11;


/**
 * Write a description of class Rice here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Rice extends Crop implements Transportable
{
    public Rice(String name, String season, double area){
        super(name,season,area);
    }
    @Override
    public String calculateWaterRequirement()
    {
        return "high water requirement";
    }
    @Override
    public double calculateYield()
    {
        return getlandArea() *50;
        //50 is kg of crop produced
    }
    @Override
    public double calculateTransportationCost(){
        return calculateYield() *200;
    }
    @Override
    public String getTransportMethod() {
        return "Truck";
    }
}