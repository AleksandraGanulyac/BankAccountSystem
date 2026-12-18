public class BankAccount {

    private int ID;
    private String name;
    private double balance;

    BankAccount(String name){
        this.name = name;
        balance = 0;
    }

    //Установка ID
    public void setID(int ID) {
        this.ID = ID;
    }

    //Устанавливаем баланс / пополнить счет
    public boolean setBalance(double balance) {
        if(balance < 0){
            System.out.println("Указанное число должно быть больше 0");
            return false;
        }
        this.balance += balance;
        return true;
    }

    //Снять деньги
    public boolean withdrawMoney(double withdraw){
        if(withdraw < 0){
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


