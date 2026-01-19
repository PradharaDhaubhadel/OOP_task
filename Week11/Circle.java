package Week11;


/**
 * Write a description of class Circle here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Circle extends Shape
{
    public int radius;
    
    public Circle(int side, int radius)
    {
        super(side);
        this.radius = radius;

    }
    @Override
    public double calculateArea()
    {
        return ((22/7)*radius*radius);
    }
    
    @Override
    public double calculatePerimeter()
    {
        return 2 * (22/7) *radius;
    }
    
    @Override
    public void draw()
    {
        System.out.println("Area: "+calculateArea() +" Perimeter: "+calculatePerimeter());
    }
}