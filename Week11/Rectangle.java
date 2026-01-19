package Week11;


/**
 * Write a description of class Rectangle here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Rectangle extends Shape
{
    public int length;
    public int breadth;
    
    public Rectangle(int side, int length, int breadth)
    {
        super(side);
        this.length = length;
        this.breadth = breadth;
    }
    @Override
    public double calculateArea()
    {
        return length * breadth;
    }
    
    @Override
    public double calculatePerimeter()
    {
        return 2 * this.calculateArea();
    }
    
    @Override
    public void draw()
    {
        System.out.println("Area: "+calculateArea() +" Perimeter: "+calculatePerimeter());
    }
}