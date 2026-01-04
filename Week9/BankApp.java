package Week9;


public class BankApp 
{
    public static void main(String[] args) 
    {
        SavingAccount sa=new SavingAccount(100, "Tom", 100000, 8);
        CurrentAccount ca=new CurrentAccount(101, "John", 50000, 5000);
        System.out.println("Saving Account:");
        sa.deposit(5000);
        System.out.println("Interest: " + sa.calculateInterest());
        System.out.println("Current Balance: " + sa.getBalance());
        System.out.println("Current Account:");
        ca.deposit(7000);
        ca.withdraw(10000);
        System.out.println("Current Balance: " + ca.getBalance());
    }
}
