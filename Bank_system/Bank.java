package Bank_system;

import java.util.concurrent.ThreadLocalRandom;
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Bank {
    private ArrayList<Account> accountDatabase = new ArrayList<>();

    public Bank(){
        
    }

    public String generateAccountNumber(){
        while(true){
            StringBuilder digits = new StringBuilder();
            for (int i = 0; i < 9; i++) {
                int digit = ThreadLocalRandom.current().nextInt(10);
                digits.append(digit);
            }
            String accountNumber = "1001-"+ digits +"-18";

            boolean exist = false;
            // Verifying if the Account number has already been attribuated
            for (Account account : accountDatabase) {
                if (account.getAccountNumber().equals(accountNumber)) {
                    exist = true;
                    break;
                }
            }

            if (!exist) {
                return accountNumber;
            }
            // if attribuated a new account number wil be generated
        }
    }

    public String dateOfCreation(){
        LocalDateTime currentDate = LocalDateTime.now();
        DateTimeFormatter formater = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String formattedDate = currentDate.format(formater);
        return formattedDate;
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
        var accountNumber = generateAccountNumber();
        var dateOfCreation = dateOfCreation();
        switch (choice) {
            case 1 -> {
                newAccount = new CurrentAccount(accountNumber, owner, dateOfCreation, balance);
            }
            case 2 -> {
                newAccount = new SavingAccount(accountNumber, owner, dateOfCreation, balance);
            }
        
            default -> {
                System.out.println("Invalid choice\n");
                return;
            }
        }

        if (newAccount != null) {
            accountDatabase.add(newAccount);
            System.out.printf("\nNew Account created. Here are the Informations: \n\n%s",newAccount);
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
                    System.out.printf("\n%s",ca);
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

    public void transferMoney(Scanner scan, String accountNumber1, double amountToTransfer, String accountNumber2){
        Account account1 = findAccount(accountNumber1);
        Account account2 = findAccount(accountNumber2);

        if (account1==null || account2==null) {
            System.out.println("One of the given account numbers doesn't exists.");
            return;
        }
        if (!(account1.getClass() == account2.getClass())) {
            System.out.printf("""
                It isn't possible to transfer money between accounts of different types
                Account 1: %s
                Account 2: %s
            """, account1.getClass(), account2.getClass());
            return;
        }
        if (amountToTransfer > account1.getBalance()) {
            System.out.printf("There isn't enough money in the Account N° %s to transfer in the Account N° %s \n", accountNumber1, accountNumber2);
            return;
        }
        

        System.out.printf("""
            \n
            Sending Account:
            %s

            Receiving Account:
            %s

            Amount to transfer: %.2f €
        """, account1, account2, amountToTransfer);
        System.out.print("Do you really want to do this Transfer (yes|no)?: ");
        String ans = scan.nextLine().toLowerCase();

        if (ans.equals("yes")) {
            account1.setBalance(account1.getBalance() - amountToTransfer);
            account2.setBalance(account2.getBalance() + amountToTransfer);
            System.out.printf("""
                \nTransfer done succesfully. Informations of the Transaction: 
                Sending Account:
                %s

                Receiving Account:
                %s

                Transfered Amount: %.2f€
            """, account1, account2, amountToTransfer);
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
