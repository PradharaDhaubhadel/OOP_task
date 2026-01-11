package Week10;


/**
 * Write a description of class HospitalApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class HospitalApp
{
    public static void main(String[] args)
    {
        Doctor p1 = new Doctor(101,"Purnima","Bones",8000);
        System.out.println(p1);
        System.out.println("Total Salary: "+p1.calculateSalary());
        
        Doctor p2 = new Doctor(102,"Sirapa","Eye",8000);
        System.out.println(p2);
        System.out.println("Total Salary: "+p2.calculateSalary(10000));
        
        Nurse p3 = new Nurse(103,"Sophiya","Morning",6000);
        System.out.println(p3);
        System.out.println("Total Salary: "+p3.calculateSalary());
        
        
    }
}