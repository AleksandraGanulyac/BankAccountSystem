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
}
