package Week11;


/**
 * Write a description of class CropApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CropApp
{
    public static void main(String[] args){
        Rice c1 = new Rice("Rice: monsoon crop","Monsoon",134);
        c1.displayInfo();
        System.out.println(c1.calculateWaterRequirement());
        System.out.println(c1.calculateYield());
        
        Transportable t1 = c1;
        System.out.println(t1.calculateTransportationCost());
        System.out.println(t1.getTransportMethod());
        
        Wheat c2 = new Wheat("Wheat: winter crop","Winter",120);
        c2.displayInfo();
        System.out.println(c2.calculateWaterRequirement());
        System.out.println(c2.calculateYield());
        
        Transportable t2 = c2;
        System.out.println(t2.calculateTransportationCost());
        System.out.println(t2.getTransportMethod());
      
        Maize c3 = new Maize("Maize: Hill-friendly crop","Summer",115);
        c3.displayInfo();
        System.out.println(c3.calculateWaterRequirement());
        System.out.println(c3.calculateYield());
        
        Transportable t3 = c3;
        System.out.println(t3.calculateTransportationCost());
        System.out.println(t3.getTransportMethod());
    }
}