
/**
 * This class creates a bank account that can calculate withdrawls, deposits, and monthly interest.
 *
 * @author Justin Leon, noelnitsuj@gmail.com
 * @since 10/26/2025
 * @version v1.0
 */
public class BankAccount
{
    private double balance;
    private double withdraw;
    private double interest;
    private double deposit;
    private double monthlyIntRate;
    /**
     * Constructor for objects of class BankAccount. sets monthlyIntRate to .044/12
     */
    public BankAccount()
    {
        monthlyIntRate = 0.044/12;
        withdraw = 0;
        interest = 0;
        deposit = 0;
        balance = 0;
    }

    /**
     * Constructor for objects of class BankAccount.
     *
     * @param  int representing the balance of the account and a double representing the interest rate.
     * 
     */
    public BankAccount(int inBalance, double intRate){
        balance = (double)inBalance;
        monthlyIntRate = (intRate/100)/12;
        withdraw = 0;
        interest = 0;
        deposit = 0;
    }
    /**
     * Constructor for the objects of class BankAccount.
     *
     * @param  double representing the balance of the account and a double representing the interest rate.
     * 
     */
    public BankAccount(double inBalance, double intRate){
        balance = inBalance;
        monthlyIntRate = (intRate/100)/12;
        withdraw = 0;
        interest = 0;
        deposit = 0;
    }
    /**
     * makes a deposit to the account.
     *
     * @param  double representing the amount deposited.
     */
    public void makeDeposit(double add){
        balance += add;
        deposit += add;
    }
    /**
     * makes a deposit.
     *
     * @param  int representing the amount deposited.
     */
    public void makeDeposit(int add){
        balance += (double)add;
        deposit += (double)add;
    }
    /**
     * Makes a withdraw, subtracting from the balance.
     *
     * @param  double representing the amount withdrawn
     * 
     */
    public void makeWithdraw(double sub){
        balance -= sub;
        withdraw += sub;
    }
    /**
     * Makes a withdraw, subtracting from the balance.
     *
     * @param  double representing the amount withdrawn
     * 
     */
    public void makeWithdraw(int sub){
        balance -= (double)sub;
        withdraw += (double)sub;
    }
    /**
     * updates the balance based off a month's interest earned.
     *
     * 
     */
    public void calcInterest(){
        interest += balance * monthlyIntRate;
        if(balance > 0){
            balance += balance * monthlyIntRate;
        }
        
    }
    /**
     * Accesses the balance field of BankAccount.
     *
     * @return  returns a double representing the balance.
     */
    public double getBalance(){
        return balance;
    }
    /**
     * Gives the total amount deposited to the bank.
     *
     * @return  double representing the total amount deposited.
     */
    public double getDeposit(){
        return deposit;
    }
    /**
     * Gives the total amount withdrawn from the bank.
     *
     * @return  returns a double representing the total amount withrawn.
     */
    public double getWithdraw(){
        return withdraw;
    }
    /**
     * Gives the total amount of interest earned from that bank account,
     *
     * @return  returns a double representing the total interest earned.
     */
    public double getInterest(){
        return interest;
    }
    
    
}