import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int choice;
        RegistryAccount registryAccount = new RegistryAccount();
        BankService bankService = new BankService(registryAccount);
        boolean work = true;
        while(work){
            System.out.println("========== BANK SYSTEM ==========");
            System.out.println();
            System.out.println("1. Создать банковский счёт");
            System.out.println("2. Пополнить счёт");
            System.out.println("3. Снять деньги");
            System.out.println("4. Перевести деньги");
            System.out.println("5. Посмотреть баланс");
            System.out.println("6. Посмотреть информацию о счёте");
            System.out.println("7. Посмотреть историю операций");
            System.out.println("8. Посмотреть все счета");
            System.out.println("0. Выход");
            System.out.println();
            System.out.println("Выберите действие: ");

            choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice){
                case 1:
                    System.out.println("Введите имя: ");
                    String name = scanner.nextLine();
                    registryAccount.createBankAccounts(name);
                    System.out.println();
                    break;
                case 2:
                    System.out.println("Введите ID аккаунта: ");
                    int ID = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Введите сумму пополнения: ");
                    double money = scanner.nextDouble();
                    scanner.nextLine();

                    bankService.replenishment(ID, money);
                    break;
                case 3:
                    System.out.println("Введите ID аккаунта: ");
                    ID = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Введите сумму снятия: ");
                    money = scanner.nextDouble();
                    scanner.nextLine();

                    bankService.withdraw(ID, money);
                    break;
                case 4:
                    System.out.println("Введите ID отправителя: ");
                    ID = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Введите ID получателя: ");
                    int recipientID = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Введите сумму снятия: ");
                    money = scanner.nextDouble();
                    scanner.nextLine();

                    bankService.remittance(ID, recipientID, money);
                    break;
                case 5:
                    System.out.println("Введите ID пользователя: ");
                    ID = scanner.nextInt();
                    scanner.nextLine();

                    if(registryAccount.getNescessaryAccount(ID) == null){
                        return;
                    }
                    System.out.println("Ваш баланс: " + registryAccount.getNescessaryAccount(ID).getBalance());
                    break;
                case 6:
                    System.out.println("Введите ID пользователя: ");
                    ID = scanner.nextInt();
                    scanner.nextLine();

                    bankService.getInformation(ID);
                    break;
                case 7:
                    bankService.allOperations();
                    break;
                case 8:
                    registryAccount.getBankAccounts();
                    break;
                case 0:
                    work = false;
                    break;
            }
        }
        scanner.close();
    }
}
