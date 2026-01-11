package Week10;


/**
 * Write a description of class ScienceStudents here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ScienceStudents extends Student
{
    public ScienceStudents(int rollNo, String Name, int marks)
    {
        super(rollNo,Name,marks);
    }
    
    @Override
    public double calculateResult()
    {
        double marks = super.calculateResult();
        return marks;
    }
    
    public double calculateResult(int graceMarks)
    {
        double mark = this.calculateResult() + graceMarks;
        return mark;
    }
}