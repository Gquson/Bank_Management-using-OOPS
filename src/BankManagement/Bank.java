package BankManagement;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
public class Bank {
    private List <Account> accounts = new ArrayList<>();

    public void addAccount(Account acc){
        accounts.add(acc);
        System.out.println("Account Created successfully for "+acc.getCustomerName());
    }

    public Account findAccount(String accNo){
        for(Account a:accounts){
            if(a.getAccountNumber().equals(accNo)) return a;
        }
        return null;
    }

    public void displayAllAccounts(){
        for(Account a:accounts){
            a.displayInfo();
            System.out.println("__________________________");
        }
    }

    public void saveData(){
        try(ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("bankdata.ser"))){
            out.writeObject(accounts);
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    @SuppressWarnings("unchecked")
    public void loadData(){
        try(ObjectInputStream in = new ObjectInputStream(new FileInputStream("bankdata.ser"))){
            accounts = (List<Account>) in.readObject();
        }
        catch(Exception e){
            accounts = new ArrayList<>();
        }
    }

}
