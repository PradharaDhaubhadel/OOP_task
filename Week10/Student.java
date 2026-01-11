package Week10;


/**
 * Write a description of class Student here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Student
{
    private int rollNo;
    private String Name;
    private int marks;
    
    public Student(int rollNo, String Name, int marks)
    {
        this.rollNo = rollNo;
        this.Name = Name;
        this.marks = marks;
    }
    
    public  void setrollNo(int rollNo){
        this.rollNo = rollNo;
    }
    public int getrollNo()
    {
        return this.rollNo;
    }
    public  void setName(String Name){
        this.Name = Name;
    }
    public String getName()
    {
        return this.Name;
    }
    public  void setmarks(int marks){
        this.marks = marks;
    }
    public int getMarks()
    {
        return this.marks;
    }
    
    public double calculateResult()
    {
        return 25;
    }
    
    @Override
    public String toString()
    {
        return "Students details --> Rollno: "+getrollNo() +",Name: "+getName() +",Marks; "+getMarks();
    }
}