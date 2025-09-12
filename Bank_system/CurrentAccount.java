package Bank_system;

public class CurrentAccount extends Account{
    private double dispoLimit = 500;

    public CurrentAccount(String accountNumber, String accountOwner, double balance, double dispoLimit) {
        super(accountNumber, accountOwner, balance);
    }

    @Override
    public String toString() {
        return String.format("Account Type: Current Account\n") + super.toString();
    }

    @Override
    public void withdraw(double amount) {
        if (amount < 0 ) {
            System.out.println("The Amount to withdraw should be positive\n\n");
            return;
        }else if (amount > this.getBalance()) {
            System.out.println("You don't have enough money to withdraw this amount\n\n");
            return;
        }else if (amount > dispoLimit){
            System.out.println("""
                    You can't withdraw more than 500€. For such a Transaction you have
                    to go the Bank.\n\n
                    """);
        }

        var Balance = this.getBalance();
        Balance -= amount;
        System.out.printf("Withdrawal successfully done.\nActual Balance: %.2f €\n\n", this.getBalance());
        super.withdraw(amount);
    };

    @Override
    public void monatsabschluss() {
        if (getBalance() < 0) {
            var Balance = this.getBalance();
            Balance -= 5;
        }
    }

    
}
