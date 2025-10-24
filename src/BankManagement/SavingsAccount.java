package BankManagement;
public class SavingsAccount extends Account {
    private static final double MIN_BALANCE = 500.0;

    public SavingsAccount(String accNo, String name, double balance) {
        super(accNo,name,balance);
    }
    @Override
    public void withdraw(double amount) {
        if(getBalance()-amount<MIN_BALANCE){
            System.out.println("Insufficient Balance! Minimum Balance: " + MIN_BALANCE + "Required");
        }else{
            setBalance(getBalance()-amount);
            System.out.println("Withdraw Successfully , Remaining Balance: "+getBalance());
        }
    }
    @Override
    public void deposit(double amount) {
        setBalance(getBalance()+amount);
        System.out.println("Deposited "+amount+" Successfully");
    }
}
