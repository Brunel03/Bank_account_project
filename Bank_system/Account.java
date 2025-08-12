package Bank_system;

import java.util.Scanner;
import java.util.Locale;

public class Account{
    String accountNumber, accountOwner;
    double balance;

    public Account(String accountNumber, String accountOwner, double balance){
        this.accountNumber = accountNumber;
        this.accountOwner = accountOwner;
        this.balance = balance;
    }

    @Override
    public String toString(){
        String format = String.format("Account Number: %s\nOwner's name: %s\nBalance: %.2f €\n",
        this.accountNumber, this.accountOwner, this.balance);
        return format;
    }

    public void deposit(){
        Scanner scan = new Scanner(System.in).useLocale(Locale.US);

        System.out.print("Enter the amount to deposit: ");
        double amount = scan.nextDouble();
        scan.next();
        this.balance += amount;
        System.out.printf("Deposit successfully done.\nActual Balance: %.2f €\n", this.balance);

        scan.close();
    }

    public void withdraw(){
        Scanner scan = new Scanner(System.in).useLocale(Locale.US);

        System.out.print("Enter the amount to withdraw: ");
        double amount = scan.nextDouble();
        scan.next();
        this.balance -= amount;
        System.out.printf("Withdrawal successfully done.\nActual Balance: %.2f\n €", this.balance);

        scan.close();
    }

    public void checkBalance(){
        System.out.printf("Actual Balance: %.2f €\n", this.balance);
    }

    public static void main(String[] args) {
        Account account1 = new Account("1001-287465640-18", "Robert Thomson", 10000);
        System.out.println(account1);
    }
}