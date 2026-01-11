package Week10;


/**
 * Write a description of class ExamApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ExamApp
{
    public static void main(String[] args)
    {
        ManagementStudents s1 = new ManagementStudents(10,"Abc",80);
        System.out.println(s1);
        System.out.println("Total: "+ s1.calculateResult());
        
        ScienceStudents s2 = new ScienceStudents(12,"Xyz",40);
        System.out.println(s2);
        System.out.println("Total: "+ s2.calculateResult(10));
        
        
    }
}