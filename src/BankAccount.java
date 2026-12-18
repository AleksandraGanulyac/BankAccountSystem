import java.util.ArrayList;
import java.util.List;

public class BankAccount {

    private int ID;
    private String name;
    private double balance;

    private ArrayList<Transaction> history = new ArrayList<>(); // Иcтория операций по аккаунту

    public void addTransaction(int ID, String type, double sum, double balance, String description){
        history.add(new Transaction(ID, type, sum, balance, description));
    }

    public List<Transaction> getHistory() {
        return List.copyOf(history);
    }

    public void allTransaction(){
        System.out.println("История счета " + ID + ":");
        System.out.println();
        if(history.isEmpty()){
            System.out.println("Операций еще не было");
             return;
        }
        for(Transaction transaction : history){
            System.out.println("ID: " + transaction.getID() + " " + transaction.getType() + ": " + transaction.getSum());
            System.out.println(transaction.getDescription());
            System.out.println("Баланс после операции: " + transaction.getBalance());
            System.out.println();
        }
    }

    BankAccount(String name){
        this.name = name;
        balance = 0;
    }

    //Установка ID
    public void setID(int ID) {
        this.ID = ID;
    }

    //пополнить счет
    public boolean deposit(double sum) {
        if(sum <= 0){
            System.out.println("Указанное число должно быть больше 0");
            return false;
        }
        balance += sum;
        return true;
    }

    //Снять деньги
    public boolean withdrawMoney(double withdraw){
        if(withdraw <= 0){
            System.out.println("Число должно быть больше нуля");
            return false;
        }
        if(withdraw > balance){
            System.out.println("Недостаточно средств");
            return false;
        }

        balance -= withdraw;
        return true;
    }

    //посмотреть баланс
    public double getBalance() {
        return balance;
    }

    //информация о счете
    public String getAccountWrite(){
        return ID + " " + name + " " + balance;
    }

    public int getID() {
        return ID;
    }

    public String getName() {
        return name;
    }
}


