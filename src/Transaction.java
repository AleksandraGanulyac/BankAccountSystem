public class Transaction {

    private RegistryAccount registryAccount;

    public Transaction(RegistryAccount registryAccount) {
        this.registryAccount = registryAccount;
    }

    //Пополнение
    public void replenishment(int ID, double money){
        BankAccount account = registryAccount.getNescessaryAccount(ID);
        account.setBalance(money);
        System.out.println("Вы пополнили счет: +" + money);
        System.out.println("Ваш баланс составляет: " + account.getBalance());
    }

    //Снятие
    public void withdraw(int ID, double money){
        BankAccount account = registryAccount.getNescessaryAccount(ID);
        if(account.withdrawMoney(money)){
            System.out.println("Вы сняли деньги: -" + money);
            System.out.println("Ваш баланс составляет: " + account.getBalance());
        }

    }

    //Перевод
    public void remittance(int senderID, int recipientID, double sum){
        BankAccount senderAccount = registryAccount.getNescessaryAccount(senderID);
        BankAccount recipientAccount = registryAccount.getNescessaryAccount(recipientID);

        if(senderAccount.withdrawMoney(sum) && recipientAccount.setBalance(sum)){
            System.out.println("Аккаунт " + senderAccount.getID() + " " + senderAccount.getName() +
                    " отправил(а) " + sum + " пользователю " + recipientAccount.getID() + " " + recipientAccount.getName());
            return;
        }
        System.out.println("Перевод не удался");
    }

    //Информация об аккаунте
    public void getInformation(int ID){
        BankAccount account = registryAccount.getNescessaryAccount(ID);

        System.out.println("========== BANK ACCOUNT ==========");
        System.out.println();
        System.out.println("Номер счета: " + account.getID());
        System.out.println("Владелец: " + account.getName());
        System.out.println("Баланс: " + account.getBalance());
        System.out.println();
        System.out.println("Количество операций: ");//Дописать
        System.out.println("Последняя операция: ");//Дописать
        System.out.println();
        System.out.println("==================================");
    }
}
