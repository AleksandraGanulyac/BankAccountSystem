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
    public void setBalance(double balance) {
        if(balance < 0){
            System.out.println("Указанное число должно быть больше 0");
            return;
        }
        this.balance += balance;
    }

    //Снять деньги
    public void withdrawMoney(double withdraw){
        if(withdraw < 0){
            System.out.println("Число должно быть больше нуля");
            return;
        }
        if(withdraw > balance){
            System.out.println("Недостаточно средств");
            return;
        }

        balance -= withdraw;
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
}


