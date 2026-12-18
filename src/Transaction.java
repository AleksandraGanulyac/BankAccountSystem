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
}
