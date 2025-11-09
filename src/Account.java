import java.util.ArrayList;
import java.util.List;


public class Account {
    private String accountNumber;

    private String username;

    private String password;

    private double balance;

    List<String> statement = new ArrayList<String>();

    public boolean deposit(double amount) {

        if (amount > 0) {
        this.balance = balance + amount;
        statement.add("Deposit: "+amount);
        return true;
        }else{
            return false;
        }
    }
    public boolean withdraw(double amount) {
        if(amount > 0 && amount <= balance) {
        this.balance = balance - amount;
        statement.add("Withdraw: "+amount);
        return true;
        }else{
            return false;
        }
    }


    public double getBalance(){
        return this.balance;
    }
    public String getUsername(){
        return this.username;
    }
    public String getAccountNumber(){
        return this.accountNumber;
    }

    public String getPassword(){
        return this.password;
    }
    public void setAccountNumber(String accountNumber){
        this.accountNumber = accountNumber;
    }
    public void setUsername(String username){
        this.username = username;
    }
    public void setPassword(String password){
        this.password =  password;
    }

}
