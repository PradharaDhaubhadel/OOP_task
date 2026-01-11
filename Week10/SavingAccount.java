package Week10;


/**
 * Write a description of class SavingAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SavingAccount extends Account
{
    public SavingAccount(int acc, int balance, String name)
    {
        super(acc,balance,name);
    }
    
    @Override
    public int interest()
    {
        return super.interest() + 100;
    }
    
    public int interest(int rate)
    {
        
        return (super.getbalance() * rate * 5) / 100 ;
    }
}