package Week11;


/**
 * Write a description of class Shape here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public abstract class Shape implements Drawable
{
    private int side;
    public Shape(int side)
    {
        this.side = side;
    }
    public int getside()
    {
        return this.side;
    }
    public void displayShapeInfo()
    {
        System.out.println("Sides: "+this.side);
    }
    public abstract double calculateArea();
    public abstract double calculatePerimeter(); 
}
