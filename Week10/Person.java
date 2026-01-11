package Week10;


/**
 * Write a description of class Person here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Person
{
    private int Id;
    private String Name;
    
    public Person(int id, String name)
    {
        this.Id = id;
        this.Name = name;
    }
    
    public void setId(int id)
    {
        this.Id = id;
    }
    public int getId()
    {
        return this.Id;
    }
    
    public void setName(String name)
    {
        this.Name = name;
    }
    public String getName()
    {
        return this.Name;
    }
    
    public double calculateSalary()
    {
        return 10000;
    }
    
    @Override
    public String toString()
    {
        return "Person details --> person id: "+getId() +", person Name: "+getName();
    }
}