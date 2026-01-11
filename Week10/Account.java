package Week10;


/**
 * Write a description of class Account here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Account
{
    private int acc;
    private int balance;
    private String name;
    
    public Account(int acc, int balance, String name)
    {
        this.acc = acc;
        this.balance = balance;
        this.name = name;
    }
    
    public void setacc(int acc)
    {
        this.acc = acc;
    }
    
    public int getacc()
    {
        return this.acc;
    }
    
    public void setbalance(int balance)
    {
        this.balance = balance;
    }
    
    public int getbalance()
    {
        return this.balance;
    }
    
    public void setname(String name)
    {
        this.name = name;
    }
    
    public String getname()
    {
        return this.name;
    }
    
    @Override
    public String toString()
    {
        return "Details --> Account: "+getacc() +", Balance: "+getbalance()+ ", Name: "+getname();
    }
    
    public int interest()
    {
        return 100;
    }
}
