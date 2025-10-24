package BankManagement;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Bank bank = new Bank();
        bank.loadData();
        while(true){
            System.out.println("\n BANK MANAGEMENT SYSTEM");
            System.out.println("1. Create Savings Account");
            System.out.println("2.Create Current Account");
            System.out.println("3.Deposit");
            System.out.println("4.Withdraw");
            System.out.println("5.Display All Accounts");
            System.out.println("6.Exit");
            int choice = input.nextInt();
            switch(choice){
                case 1 ->{
                    System.out.println("Enter your account number : ");
                    String accNo = input.next();
                    System.out.println("Enter Name : ");
                    String name = input.next();
                    System.out.println("Enter Openeing Balance : ");
                    double bal = input.nextDouble();
                    bank.addAccount(new SavingsAccount(accNo,name,bal));
                }
                case 2 ->{
                    System.out.println("Enter your account number : ");
                    String accNo = input.next();
                    System.out.println("Enter Name : ");
                    String name = input.next();
                    System.out.println("Enter Openeing Balance : ");
                    double bal = input.nextDouble();
                    bank.addAccount(new CurrentAccount(accNo,name,bal));
                }
                case 3 ->{
                    System.out.println("Enter your account number : ");
                    String accNo = input.next();
                    Account acc = bank.findAccount(accNo);
                    if(acc!=null){
                        System.out.println("Enter Amount to Deposit : ");
                        acc.deposit(input.nextDouble());
                    }else{
                        System.out.println("Account not found");
                    }

                }
                case 4 ->{
                    System.out.println("Enter your account number : ");
                    String accNo = input.next();
                    Account acc = bank.findAccount(accNo);
                    if(acc!=null){
                        System.out.println("Enter Amount to Withdraw : ");
                        acc.withdraw(input.nextDouble());
                    }else{
                        System.out.println("Account not found");
                    }

                }
                case 5 -> bank.displayAllAccounts();
                case 6 ->{
                    bank.saveData();
                    System.out.println("Account list has been saved......");
                    input.close();
                    return;
                }
                default -> System.out.println("Invalid Input !");


            }
        }
    }
}