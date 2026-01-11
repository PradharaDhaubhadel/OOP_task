package Week10;


/**
 * Write a description of class OrderApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class OrderApp
{
    public static void main(String[] args)
    {
        NormalOrder o1 = new NormalOrder(101,"Abc",300d);
        System.out.println(o1);
        System.out.println("Total: "+o1.calculateFinalAmount());
        
        PremiumOrder o2 = new PremiumOrder(102,"Xyz",800d);
        System.out.println(o2);
        System.out.println("Total: "+o2.calculateFinalAmount(50d));
    }
}