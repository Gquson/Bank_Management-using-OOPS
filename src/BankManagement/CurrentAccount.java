package BankManagement;
public class CurrentAccount extends Account {
    private static final double OVERDRAFT_LIMIT = -20000;

    public CurrentAccount(String accNo, String name, double balance) {
        super(accNo,name,balance);
    }
    @Override
    public void withdraw(double amount) {
        if(getBalance()-amount<OVERDRAFT_LIMIT){
            System.out.println("Overdraft Limit Reached");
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
