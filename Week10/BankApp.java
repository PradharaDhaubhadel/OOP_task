package Week10;


/**
 * Write a description of class BankApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankApp
{
    public static void main(String[] args)
    {
        CurrentAccount a1 = new CurrentAccount(10111,23000,"Abc");
        SavingAccount a2 = new SavingAccount(100111,45000,"Xyz");
        
        System.out.println(a1);
        System.out.println("Intreset: "+a1.interest(10));
        System.out.println(a2);
        System.out.println("Intreset: "+a2.interest(10));
    }
}