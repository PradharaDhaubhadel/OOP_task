package Week10;


/**
 * Write a description of class CurrentAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CurrentAccount extends Account
{
    public CurrentAccount(int acc, int balance, String name)
    {
        super(acc,balance,name);
    }
    
    @Override
    public int interest()
    {
        return super.interest() + 500;
    }
    
    public int interest(int rate)
    {
        return (super.getbalance() * rate * 5) / 100 ;
    }
    
}