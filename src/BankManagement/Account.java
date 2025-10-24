package BankManagement;
import java.io.Serializable;
public abstract class Account implements Serializable{
    private String accountNumber;
    private double balance;
    private String customerName;

    public Account(String accountNumber,  String customerName,double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.customerName = customerName;
    }


    public abstract void deposit(double amount);
    public abstract void withdraw(double amount);

    public String getAccountNumber() {
        return accountNumber;
    }
    public String getCustomerName() {
        return customerName;
    }
    public double getBalance() {
        return balance;
    }
    protected void setBalance(double balance) {
        this.balance = balance;
    }
    public void displayInfo(){
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Balance: Rs." + balance);
    }
}
