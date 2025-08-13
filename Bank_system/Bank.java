package Bank_system;

import java.util.concurrent.ThreadLocalRandom;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Locale;

public class Bank {
    //final String name;
    private ArrayList<Account> accountDatabase = new ArrayList<>();
    private ArrayList<String> matriculationDatabase = new ArrayList<>();

    public Bank(){
        //this.name = "Brunel International Bank";
    }

    public String generateAccountNumber(){
        StringBuilder digits = new StringBuilder();
        while(true){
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

    public Account createAccount(Scanner scan){
        // Infos of the account
        System.out.print("Enter the name of the account's owner: ");
        String owner = scan.nextLine();
        System.out.print("Enter the Balance: ");
        double balance = scan.nextDouble();
        // create the account
        Account account = new Account(generateAccountNumber(), owner, balance);
        // adding it to the database
        accountDatabase.add(account);
        System.out.printf("New Account created. Here are the informations: \n%s", account);

        return account;
    }

    public void availableAcconuts(){
        // Verify if the Account database is empty
        if (accountDatabase.isEmpty()) {
            System.out.println("No Account available\n");
            return;
        }
        // If not empty
        System.out.println("Available Account(s):");
        for (Account account : accountDatabase) {
            System.out.println(account);
        }
 
    }

    public void operateOnAnAccount(Scanner scan){
        System.out.print("Enter the Number of the account you want to delete: ");
        String matriculation1 = scan.nextLine();

        for (Account account : accountDatabase) {
            if (account.accountNumber.equals(matriculation1)) {
                System.out.println(account);
            }
        }

        while (true) {
            System.out.print("""
                    Available Operations:\n
                    1- Deposit\n
                    2- Withdrawal\n
                    3- Check Balance\n
                    4- Return to main menu\n
                    Your Choice: 
                    """);
            int choice = scan.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter the amount to deposit: ");
                    double amount1 = scan.nextDouble();
                    account.deposit(amount1);
                }
                case 2 -> {
                    System.out.print("Enter the amount to withdraw: ");
                    double amount2 = scan.nextDouble();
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

    public void deleteAccount(Scanner scan){
        System.out.print("Enter the Number of the account you want to delete: ");
        String matriculation2 = scan.nextLine();

        for (Account account : accountDatabase) {
            if (account.accountNumber.equals(matriculation2)) {
                accountDatabase.remove(account);
            }
        }
        System.out.printf("Account N° %s has been succesfully deleted\n", matriculation2);

    }
}
