package banking;

public class BankAccount {
    //Account attributes
    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    //Default constructor
    public BankAccount() {
        this("TEMP-000","Not Assigned", "Savings", 0.0);
    }

    //Parametised constructor
    public BankAccount(String accountNumber,
                       String accountHolder,
                       String accountType,
                       double balance) {

                        setAccountNumber(accountNumber);
                        setAccountHolder(accountHolder);
                        setAccountType(accountType);

                        if (balance< 0) {
                            throw new IllegalArgumentException(
                                "Initial balance cannot be negative."
                            );
                        }
                        this.balance = balance;
                       }
    //Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

//Setters
public void setAccountNumber(String accountNumber) {
    if(accountNumber == null || accountNumber.trim().isEmpty()) {
        throw new IllegalArgumentException("Account number cannot be empty.");
    }

    this.accountNumber = accountNumber.trim();
}

public void setAccountHolder(String accountHolder) {
    if(accountHolder == null || accountHolder.trim().isEmpty()) {
        throw new IllegalArgumentException("Account holder cannot be empty.");
    }

    this.accountHolder = accountHolder.trim();
}

public void setAccountType(String accountType) {
    if(accountType == null) {
        throw new IllegalArgumentException("Account type cannot be empty.");
    }

    accountType = accountType.trim();

    if(!accountType.equalsIgnoreCase("Savings") &&
       !accountType.equalsIgnoreCase("Current")) {
        throw new IllegalArgumentException(
            "Account type must be Savings or Current."
        );
       }

       this.accountType = accountType.substring(0,1).toUpperCase()
             +accountType.substring(1).toLowerCase();
}

//Deposit method
public void deposit(double amount){

    if(amount <= 0) {
        throw new IllegalArgumentException(
            "Deposit amount must be positive."
        );
    }

    balance += amount;

    System.out.println("Deposit successful!");
}

//Withdraw method
public void withdraw(double amount) {
    if(amount<= 0){
        throw new IllegalArgumentException("Withdrawal must be positive.");
    }

    if(amount>balance) {
        throw new IllegalArgumentException("Insufficient balance.");
    }
     balance -=amount;
     System.out.println("Withdrawal successful!");
}

//Display account details
public void displayAccountDetails() {
    System.out.println("Account Number: " + accountNumber);
    System.out.println("Account Holder: " + accountHolder);
    System.out.println("Account Type: " + accountType);
    System.out.println("Balance: Ksh " + balance);
}
}


    

