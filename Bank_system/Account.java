package Bank_system;

public abstract class Account{
    private String accountNumber, accountOwner;
    private double balance;

    public Account(String accountNumber, String accountOwner, double balance){
        this.accountNumber = accountNumber;
        this.accountOwner = accountOwner;
        this.balance = balance;
    }

    public abstract void monatsabschluss();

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

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount){
        if (amount < 0 ) {
            System.out.println("The Amount to withdraw should be positive\n\n");
            return;
        }

        this.balance += amount;
        System.out.printf("Deposit successfully done.\nActual Balance: %.2f €\n\n", this.balance);

    }

    public void withdraw(double amount){
        if (amount < 0 ) {
            System.out.println("The Amount to withdraw should be positive\n\n");
            return;
        }else if (amount > this.balance) {
            System.out.println("You don't have enough money to withdraw this amount\n\n");
            return;
        }

        this.balance -= amount;
        System.out.printf("Withdrawal successfully done.\nActual Balance: %.2f €\n\n", this.balance);
    }

    public void checkBalance(){
        System.out.printf("Actual Balance: %.2f €\n\n", this.balance);
    }

}