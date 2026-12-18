import java.util.ArrayList;

//Хранит 1 операцию
public class Transaction {
    private int ID;
    private String type;
    private double sum;
    private double balance;
    private String description;

    Transaction(int ID, String type, double sum, double balance, String description){
        this.ID = ID;
        this.type = type;
        this.sum = sum;
        this.balance = balance;
        this.description = description;
    }

    public int getID() {
        return ID;
    }

    public String getType() {
        return type;
    }

    public double getSum() {
        return sum;
    }

    public double getBalance() {
        return balance;
    }

    public String getDescription() {
        return description;
    }
}
