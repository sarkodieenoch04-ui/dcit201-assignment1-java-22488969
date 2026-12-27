// Name: Enoch Sarkodie Ofori
// Student ID: 22488969
// Question 1: Encapsulation Testing

public class WalletTest {

    public static void main(String[] args) {

        // Create two wallets
        MoMoWallet wallet1 = new MoMoWallet("Enoch", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kwame", "0559876543", "5678");

        System.out.println("===== MOBILE MONEY WALLET TEST =====");

        // 1. Valid deposit
        System.out.println("Valid deposit: " + wallet1.deposit(4000));

        // 2. Invalid deposit
        System.out.println("Invalid deposit: " + wallet1.deposit(0));

        // 3. Withdrawal with wrong PIN
        System.out.println("Wrong PIN withdrawal: " + wallet1.withdraw(500, "9999"));

        // 4. Successful withdrawal
        System.out.println("Successful withdrawal: " + wallet1.withdraw(1000, "1234"));

        // 5. Transfer between wallets
        System.out.println("Successful transfer: " + wallet1.transfer(wallet2, 500, "1234"));

        // Add more money to test the daily limit
        wallet1.deposit(5000);

        // 6. Withdrawal larger than balance
        System.out.println("Withdrawal exceeding balance: " + wallet2.withdraw(1000, "5678"));

        // 7. Withdrawal that breaks the daily limit
        System.out.println("Withdrawal exceeding daily limit: " + wallet1.withdraw(4000, "1234"));

        // 8. Change PIN
        System.out.println("Successful PIN change: " + wallet1.changePin("1234", "4321"));

        // Test the new PIN
        System.out.println("Withdrawal with new PIN: " + wallet1.withdraw(100, "4321"));

        // 9. Invalid phone number
        try {
            new MoMoWallet("Yaw", "123456", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number caught: " + e.getMessage());
        }

        // Display final wallet information
        System.out.println("\n===== FINAL WALLET DETAILS =====");
        System.out.println(wallet1);
        System.out.println(wallet2);

        // Display transaction counts
        System.out.println("Enoch's transactions: " + wallet1.getTransactionCount());
        System.out.println("Kwame's transactions: " + wallet2.getTransactionCount());
    }
}