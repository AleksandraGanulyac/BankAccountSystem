import java.util.ArrayList;

public class RegistryAccount {
    private ArrayList<BankAccount> bankAccounts = new ArrayList<>();
    private int nextID = 1;

    public ArrayList<BankAccount> getAccounts(){
        return bankAccounts;
    }
    public void createBankAccounts(String name){
        BankAccount account = new BankAccount(name);
        account.setID(nextID);
        nextID++;
        bankAccounts.add(account);

        System.out.println("Ваш аккаунт: ");
        System.out.println(account.getAccountWrite());

    }

    public void getBankAccounts() {
        for(BankAccount account : bankAccounts){
            System.out.println(account.getAccountWrite());
        }
    }



    //Поиск по ID
    public BankAccount getNescessaryAccount(int ID){
        if(ID > 0){
            for(BankAccount account:bankAccounts){
                if(account.getID() == ID) {
                    return account;
                }
            }
        }

        return null;
    }
}
