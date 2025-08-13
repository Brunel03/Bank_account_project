package Bank_system;

import java.util.concurrent.ThreadLocalRandom;
import java.util.ArrayList;
import java.util.Scanner;

public class Bank {
    //final String name;
    private ArrayList<Account> accountDatabase = new ArrayList<>();
    private ArrayList<String> matriculationDatabase = new ArrayList<>();

    public Bank(){
        //this.name = "Brunel International Bank";
    }

    public String generateAccountNumber(){
        while(true){
            StringBuilder digits = new StringBuilder();
            for (int i = 0; i < 9; i++) {
                int digit = ThreadLocalRandom.current().nextInt(10);
                digits.append(digit);
            }
            String accountNumber = "1001-"+ digits +"-18";

            if (!matriculationDatabase.contains(accountNumber)) {
                matriculationDatabase.add(accountNumber);
                return accountNumber;
            }
        }
    }

    public Account findAccount(String accountNumber){
        for (Account account : accountDatabase){
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null; // If the Account has not been found
    }

    public void createAccount(Scanner scanner){
        // Infos of the account
        System.out.print("\nEnter the name of the account's owner: ");
        String owner = scanner.nextLine();
        System.out.print("Enter the Balance: ");
        double balance = scanner.nextDouble();
        // create the account
        Account account = new Account(generateAccountNumber(), owner, balance);
        // adding it to the database
        accountDatabase.add(account);
        System.out.printf("\nNew Account created. Here are the informations: \n%s", account);

    }

    public void availableAcconuts(){
        // Verify if the Account database is empty
        if (accountDatabase.isEmpty()) {
            System.out.println("No Account available\n");
            return;
        }
        // If not empty
        System.out.printf("%d Available Account(s):\n\n", accountDatabase.size());
        for (Account account : accountDatabase) {
            System.out.println(account);
        }
 
    }

    public void operateOnAnAccount(Scanner scanner){
        if(accountDatabase.isEmpty()){
            System.out.println("No account in the Database. So you can't perform a transaction\n");
        }else{
            availableAcconuts();
            System.out.print("\nEnter the Number of the account on which you would like to perform Transactions: ");
            String matriculation1 = scanner.nextLine();

            Account account = findAccount(matriculation1);
            if (account == null) {
                System.out.println("No account found with that account number.\n");
                return;
            }

            while (true) {
                System.out.println(account);
                System.out.print("""
                        \nAvailable Operations:
                        1- Deposit
                        2- Withdrawal
                        3- Check Balance
                        4- Return to main menu
                        Your Choice: 
                        """);
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter the amount to deposit: ");
                        double amount1 = scanner.nextDouble();
                        account.deposit(amount1);
                    }
                    case 2 -> {
                        System.out.print("Enter the amount to withdraw: ");
                        double amount2 = scanner.nextDouble();
                        account.withdraw(amount2);
                    }
                    case 3 -> account.checkBalance();
                    case 4 -> {
                        return;
                    }
                    default -> System.out.println("Invalid Input\n");
                }
            }
        }
        

    }

    public void deleteAccount(Scanner scan){
        if (accountDatabase.isEmpty()) {
            System.out.println("No account in the Database. So you can't perform a transaction\n");
            return;
        }

        System.out.print("Enter the Number of the account you want to delete: ");
        String matriculation2 = scan.nextLine();

        Account account = findAccount(matriculation2);
        if (account != null) {
            accountDatabase.remove(account);
            System.out.printf("Account N° %s has been succesfully deleted\n", matriculation2);
        } else {
            System.out.println("No account found with that account number.\n");
        }

    }
}
