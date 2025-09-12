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
        
        System.out.println("""
                Select the Type of account that should be created
                1- Current Account
                2- Saving Account
                """);
        System.out.print("=> ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        System.out.print("\nEnter the name of the account's owner: ");
        String owner = scanner.nextLine();
        System.out.print("Enter the Balance: ");
        double balance = scanner.nextDouble();
        scanner.nextLine();

        Account newAccount = null;
        switch (choice) {
            case 1 -> {
                newAccount = new CurrentAccount(generateAccountNumber(), owner, balance);
            }
            case 2 -> {
                newAccount = new SavingAccount(generateAccountNumber(), owner, balance);
            }
        
            default -> {
                System.out.println("Invalid choice\n");
                return;
            }
        }

        if (newAccount != null) {
            accountDatabase.add(newAccount);
            System.out.printf("\nNew Account created. Here are the Informations: \n%s",newAccount);
        }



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

            if (account instanceof CurrentAccount ca) {
                while (true) {
                    System.out.println(ca);
                    System.out.print("""
                            \nAvailable Operations:
                            1- Deposit
                            2- Withdrawal
                            3- Check Balance
                            4- Check Monthly Closing
                            5- Return to Main Menu 
                        """);
                    System.out.print("Your Choice: ");
                    int choice = scanner.nextInt();
                    scanner.nextLine();

                    switch (choice) {
                        case 1 -> {
                            System.out.print("Enter the amount to deposit: ");
                            double amount1 = scanner.nextDouble();
                            ca.deposit(amount1);
                        }
                        case 2 -> {
                            System.out.print("Enter the amount to withdraw: ");
                            double amount2 = scanner.nextDouble();
                            ca.withdraw(amount2);
                        }
                        case 3 -> ca.checkBalance();
                        case 4 -> ca.monthlyClosing();
                        case 5 -> {
                            return;
                        }
                        default -> {
                            System.out.println("Invalid Input\n");
                            return;
                        }
                    }
                }
            } else if (account instanceof SavingAccount sa) {
                while (true) {
                    System.out.println(sa);
                    System.out.println("""
                            \nAvailable Operations:
                            1- Deposit
                            2- Check Balance
                            3- Check Monthly Closing
                            4- Return to Main Menu
                        """);
                    System.out.print("Your Choice: ");
                    int choice = scanner.nextInt();
                    scanner.nextLine();

                    switch (choice) {
                        case 1 -> {
                            System.out.print("Enter the amount to deposit: ");
                            double amount1 = scanner.nextDouble();
                            sa.deposit(amount1);
                        }
                        case 2 -> sa.checkBalance();
                        case 3 -> sa.monthlyClosing();
                        case 4 -> {
                            return;
                        }
                    
                        default -> {
                            System.out.println("Invalid Choice");
                            return;
                        }
                    }
                }
            }

            
        }
        

    }

    public void deleteAccount(Scanner scan){
        if (accountDatabase.isEmpty()) {
            System.out.println("No account in the Database. So you can't perform a transaction\n");
            return;
        }
        
        availableAcconuts();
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
