import java.util.ArrayList;

public class BankService {
    private RegistryAccount registryAccount;
    private int nextTransactionID = 1;

    public BankService(RegistryAccount registryAccount) {
        this.registryAccount = registryAccount;
    }

    //Пополнение
    public void replenishment(int ID, double money){
        BankAccount account = registryAccount.getNescessaryAccount(ID);
        if(account == null){
            System.out.println("Счета не существует");
            return;
        }
        if(account.deposit(money)){
            System.out.println("Вы пополнили счет: +" + money);
            System.out.println("Ваш баланс составляет: " + account.getBalance());
            account.addTransaction(nextTransactionID,"Пополнение", money, account.getBalance(), "Успешно");
            nextTransactionID++;
            return;
        }
        System.out.println("Ошибка пополнения");
    }

    //Снятие
    public void withdraw(int ID, double money){
        BankAccount account = registryAccount.getNescessaryAccount(ID);
        if(account == null){
            System.out.println("Счета не существует");
            return;
        }
        if(account.withdrawMoney(money)){
            System.out.println("Вы сняли деньги: -" + money);
            System.out.println("Ваш баланс составляет: " + account.getBalance());
            account.addTransaction(nextTransactionID, "Снятие", money, account.getBalance(), "Успешно");
            nextTransactionID++;
        }

    }

    //Перевод
    public void remittance(int senderID, int recipientID, double sum){
        BankAccount senderAccount = registryAccount.getNescessaryAccount(senderID);
        BankAccount recipientAccount = registryAccount.getNescessaryAccount(recipientID);
        if(senderAccount == null){
            System.out.println("Счета отправителя не существует");
            return;
        }
        if(recipientAccount == null){
            System.out.println("Счета получателя не существует");
            return;
        }

        if(senderAccount == recipientAccount){
            System.out.println("Перевод самому себе невозможен");
            return;
        }
        if(senderAccount.getBalance() >= sum && sum != 0 && sum > 0){
            senderAccount.withdrawMoney(sum);
            recipientAccount.deposit(sum);
            System.out.println("Аккаунт " + senderAccount.getID() + " " + senderAccount.getName() +
                    " отправил(а) " + sum + " пользователю " + recipientAccount.getID() + " " + recipientAccount.getName());
            senderAccount.addTransaction(nextTransactionID, "Перевод", sum, senderAccount.getBalance(), "Перевод пользователю " + recipientAccount.getID() + " " + recipientAccount.getName());
            recipientAccount.addTransaction(nextTransactionID,"Перевод", sum, recipientAccount.getBalance(), "Перевод от пользователя "+ senderAccount.getID() + " " + recipientAccount.getName());
            nextTransactionID++;
            return;
        }
        System.out.println("Перевод не удался");
    }

    //Информация об аккаунте
    public void getInformation(int ID){
        BankAccount account = registryAccount.getNescessaryAccount(ID);
        if(account == null){
            System.out.println("Счета не существует");
            return;
        }

        System.out.println("========== BANK ACCOUNT ==========");
        System.out.println();
        System.out.println("Номер счета: " + account.getID());
        System.out.println("Владелец: " + account.getName());
        System.out.println("Баланс: " + account.getBalance());
        System.out.println();
        System.out.println("Количество операций: " + account.getHistory().size());
        account.allTransaction();
        if(account.getHistory() == null){
            System.out.println("Операций не было");
            return;
        }
        System.out.println("Последняя операция: " + account.getHistory().getLast().getType());//Дописать
        System.out.println();
        System.out.println("==================================");
    }

    public void allOperations(){
        ArrayList<BankAccount> accounts = registryAccount.getAccounts();

        for(BankAccount account : accounts){
            if(account.getHistory().isEmpty()){
                continue;
            }
            account.allTransaction();
        }
    }
}
