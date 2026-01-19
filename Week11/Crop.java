package Week11;


/**
 * Write a description of class Crop here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public abstract class Crop
{
    private String cropName;
    private String season;
    private double landArea;
    
    public Crop(String name, String season, double landArea)
    {
        this.cropName = name;
        this.season = season;
        this.landArea = landArea;
    }
    
    public String getcropName(){
        return this.cropName;
    }
    public String getseason(){
        return this.season;
    }
    public double getlandArea(){
        return this.landArea;
    }
    
    public abstract double calculateYield();
    public abstract String calculateWaterRequirement();
    
    public void displayInfo()
    {
        System.out.println("Crop: "+cropName+ " Season: "+season+ " Land Area: "+landArea);
        
    }
    
}