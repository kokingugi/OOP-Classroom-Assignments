package banking;

public class Main {
    public static void main(String[] args) {
        //First account using default constructor
        BankAccount account1 = new BankAccount();

        account1.setAccountNumber("ACC001");
        account1.setAccountHolder("John Kamau");
        account1.setAccountType("Savings");

        //Second account using parameterised constructor
        BankAccount account2 =new BankAccount (
            "ACC002", "Mary Wanjiku", "Current", 20000
        );

        //Display account details
        System.out.println("FIRST ACCOUNT");
        account1.displayAccountDetails();

        System.out.println("\nSECOND ACCOUNT");
        account2.displayAccountDetails();

        //Demonstrate getter
        System.out.println("\nAccount holder: "
            +account2.getAccountHolder());

        //Deposit
        System.out.println("\nDEPOSIT");
        account1.deposit(5000.0);

        System.out.println("\nWITHDRAWAL");
        account1.withdraw(1000.0);

        //Invalid transactions
        System.out.println("\nINVALID TRANSACTIONS");

        try {
            account1.deposit(-500);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try{
            account2.withdraw(50000);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        //Updated details
        System.out.println("\nUPDATED ACCOUNT");
        account1.displayAccountDetails();

    }
    
}
