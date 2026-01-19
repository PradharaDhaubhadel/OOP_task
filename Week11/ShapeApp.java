package Week11;


/**
 * Write a description of class ShapeApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ShapeApp
{
    public static void main(String[] args)
    {
        Shape s1 = new Rectangle(4,5,10);
        System.out.println(s1.calculateArea());
        System.out.println(s1.calculatePerimeter());
        s1.draw();
        
        Shape s2 = new Circle(0,7);
        System.out.println(s2.calculateArea());
        System.out.println(s2.calculatePerimeter());
        s2.draw();
        
        
       
        
    }
}