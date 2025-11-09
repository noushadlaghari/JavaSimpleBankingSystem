import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Bank {

    Map<String, Account> accounts = new ConcurrentHashMap<>();


public void createAccount(String username, String password, String accountNo){

    if(accounts.containsKey(username)){
        System.out.println("Account already exists!");
        return;
    }
    Account newAccount = new Account();
    newAccount.setUsername(username);
    newAccount.setPassword(password);
    newAccount.setAccountNumber(accountNo);
    accounts.put(username, newAccount);
    System.out.println("Account created successfully!");
}
public Account login(String username, String password){
    Account currentAccount = accounts.get(username);

    if(currentAccount != null){
        if(currentAccount.getPassword().equals(password)){
            return currentAccount;
        }else{
            return null;
        }
    }else{
        return null;
    }
}

public void transfer(String fromUser, String toUser, double amount){
    Account fromAccount = accounts.get(fromUser);
    Account toAccount = accounts.get(toUser);

    if(fromAccount == null || toAccount == null){
        System.out.println("Sender or Receiver is not Found!");
        return;
    }
    if(fromAccount.equals(toAccount)){
        System.out.println("Cannot Transfer to Same Account!");
        return;
    }
    if (amount <= 0){
        System.out.println("Amount must be greater than zero!");
        return;
    }
    if(fromAccount.getBalance()<amount){
        System.out.println("Insufficient Balance!");
        return;
    }

    fromAccount.withdraw(amount);
    toAccount.deposit(amount);

    fromAccount.statement.add("Transfer to: " + toUser +  " amount: " + amount);
    toAccount.statement.add("Transfer from: " + fromUser +  " amount: " + amount);

    System.out.println("Amount: "+amount+" transferred successfully!");
}

    public void getAllAccounts() {



        System.out.println("\n📋 All Bank Accounts");
        System.out.println("--------------------------------");

        if(accounts.isEmpty()){
            System.out.println("Account List is Empty!");
        }else {

            int i = 1;
            for (Account acc : accounts.values()) {
                System.out.println(i + ". 👤 " + acc.getUsername() +
                        " | 🏷️  Account No: " + acc.getAccountNumber() +
                        " | 💰 Balance: " + acc.getBalance());
                i++;
            }

        }

        System.out.println("--------------------------------");
    }

}
