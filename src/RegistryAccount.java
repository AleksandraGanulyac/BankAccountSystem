import java.util.ArrayList;

public class RegistryAccount {
    ArrayList<BankAccount> bankAccounts = new ArrayList<>();
    int nextID = 1;

    public void createBankAccounts(String name){
        BankAccount account = new BankAccount(name);
        account.setID(nextID);
        nextID++;
        bankAccounts.add(account);

        System.out.println("Ваш аккаунт: ");
        System.out.println(account.getAccount());

    }

    public void getBankAccounts() {
        for(BankAccount account : bankAccounts){
            System.out.println(account.getAccount());
        }
    }
}
