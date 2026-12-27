// Name: IBRAHIM LAWAL | Student ID: 22468157 | Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0559876543", "4321");

        System.out.println("Valid deposit (6000): " + ama.deposit(6000.0));
        System.out.println("Invalid deposit (-50): " + ama.deposit(-50.0));
        System.out.println("Withdraw wrong PIN: " + ama.withdraw(200.0, "0000"));
        System.out.println("Successful withdraw (1000): " + ama.withdraw(1000.0, "1234"));
        System.out.println("Transfer 500 to Kwame: " + ama.transfer(kwame, 500.0, "1234"));
        System.out.println("Transfer to self (should fail): " + ama.transfer(ama, 100.0, "1234"));
        System.out.println("Kwame withdraw > balance (1000): " + kwame.withdraw(1000.0, "4321"));
        System.out.println("Ama withdraw breaking daily limit (4000): " + ama.withdraw(4000.0, "1234"));
        System.out.println("Change PIN (wrong old): " + ama.changePin("9999", "5678"));
        System.out.println("Change PIN (valid): " + ama.changePin("1234", "5678"));
        System.out.println("Withdraw with new PIN (200): " + ama.withdraw(200.0, "5678"));

        try {
            MoMoWallet badWallet = new MoMoWallet("Kofi", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }

        System.out.println("\nFinal Wallets:");
        System.out.println(ama + " | Transactions: " + ama.getTransactionCount());
        System.out.println(kwame + " | Transactions: " + kwame.getTransactionCount());
    }
}
