// Name: Enoch Sarkodie Ofori
// Student ID: 22488969
// Question 1: Encapsulation

public class MoMoWallet {

    // Private fields
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    // Daily withdrawal limit
    public static final double DAILY_LIMIT = 5000.0;

    // Constructor
    public MoMoWallet(String ownerName, String phoneNumber, String pin) {

        // Check phone number
        if (!phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0.");
        }

        // Check PIN
        if (!pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits.");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
        this.withdrawnToday = 0;
        this.transactionCount = 0;
    }
 
        // Deposit money into the wallet
    public boolean deposit(double amount) {

        if (amount <= 0) {
            return false;
        }

        balance += amount;
        transactionCount++;

        return true;
    }

        // Withdraw money from the wallet
    public boolean withdraw(double amount, String pin) {

        if (!this.pin.equals(pin)) {
            return false;
        }

        if (amount <= 0) {
            return false;
        }

        if (amount > balance) {
            return false;
        }

        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;

        return true;
    }

        // Transfer money to another wallet
    public boolean transfer(MoMoWallet to, double amount, String pin) {

        if (to == null) {
            return false;
        }

        if (to == this) {
            return false;
        }

        if (withdraw(amount, pin)) {
            return to.deposit(amount);
        }

        return false;
    }

        // Change wallet PIN
    public boolean changePin(String oldPin, String newPin) {

        if (!this.pin.equals(oldPin)) {
            return false;
        }

        if (!newPin.matches("\\d{4}")) {
            return false;
        }

        this.pin = newPin;

        return true;
    }

        // Get the owner's name
    public String getOwnerName() {
        return ownerName;
    }

    // Get the phone number
    public String getPhoneNumber() {
        return phoneNumber;
    }

    // Get the wallet balance
    public double getBalance() {
        return balance;
    }

    // Get the transaction count
    public int getTransactionCount() {
        return transactionCount;
    }

    // Get the masked phone number
    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" +
               phoneNumber.substring(7);
    }

        // Display wallet information
    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f",
                ownerName, getMaskedPhone(), balance);
    }
}