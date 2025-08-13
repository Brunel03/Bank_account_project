package Bank_system;

public class Account{
    private String accountNumber, accountOwner;
    private double balance;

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

    public String getAccountOwner() {
        return accountOwner;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount){
        this.balance += amount;
        System.out.printf("Deposit successfully done.\nActual Balance: %.2f €\n", this.balance);

    }

    public void withdraw(double amount){
        this.balance -= amount;
        System.out.printf("Withdrawal successfully done.\nActual Balance: %.2f\n €", this.balance);
    }

    public void checkBalance(){
        System.out.printf("Actual Balance: %.2f €\n", this.balance);
    }

    public static void main(String[] args) {
        Account account1 = new Account("1001-287465640-18", "Robert Thomson", 10000);
        System.out.println(account1);
        System.out.println(account1.getAccountNumber());

    }
}