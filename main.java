import Bank_system.Bank;
import java.util.Scanner;
import java.util.Locale;

public class main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Scanner scan = new Scanner(System.in).useLocale(Locale.US);

        while (true) {
            System.out.println("""
                    \n--------------- Welcome to Brunel International Bank ---------------
                    1- Create an Account
                    2- View All Accounts
                    3- Perform Transactions on an Account
                    4- Transfer Money from an Account to another one
                    5- Delete an Account
                    6- Quit
                    """);
            System.out.print("Your Choice: ");
            int choice = scan.nextInt();
            scan.nextLine();

            switch (choice) {
                case 1 -> bank.createAccount(scan);
                case 2 -> bank.availableAcconuts();
                case 3 -> bank.operateOnAnAccount(scan);
                case 4 ->{
                    System.out.print("Enter The Account number of the sending account: ");
                    String accountNumber1 = scan.nextLine();
                    System.out.print("Enter The Account number of the receiving account: ");
                    String accountNumber2 = scan.nextLine();
                    System.out.print("Enter the Amount to transfer: ");
                    double amountToTransfer = scan.nextDouble();
                    scan.nextLine();
                    bank.transferMoney(scan, accountNumber1, amountToTransfer, accountNumber2);
                }
                case 5 -> bank.deleteAccount(scan);
                case 6 -> {
                    System.out.println("Thank you for choosing us. Have a nice day");
                    scan.close();
                    return;
                }
                default -> System.out.println("Invalid Choice.\n");
            }
        }

    }
}
