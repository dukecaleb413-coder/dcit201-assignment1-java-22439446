// Name: Caleb paa kwasi Cobbina | Student ID: 22439446| Question: Q1 (Encapsulation Test)

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0209876543", "4321");

        // 1. Valid and invalid deposits
        System.out.println("Valid deposit (6000): " + ama.deposit(6000.0));
        System.out.println("Invalid deposit (-50): " + ama.deposit(-50.0));
        System.out.println("Invalid deposit (0): " + ama.deposit(0.0));

        // 2. Withdrawal with wrong PIN
        System.out.println("Withdraw wrong PIN (200): " + ama.withdraw(200.0, "9999"));

        // 3. Successful withdrawal
        System.out.println("Withdraw valid (500): " + ama.withdraw(500.0, "1234"));

        // 4. Transfer between wallets (plus invalid self/null checks)
        System.out.println("Transfer to self: " + ama.transfer(ama, 100.0, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 100.0, "1234"));
        System.out.println("Transfer Ama -> Kwame (1000): " + ama.transfer(kwame, 1000.0, "1234"));

        // 5. Withdrawal larger than balance
        System.out.println("Withdraw > balance (99999): " + ama.withdraw(99999.0, "1234"));

        // 6. Withdrawal that breaks daily limit (already withdrew 500 + 1000 = 1500 today)
        System.out.println("Withdraw > daily limit (4000): " + ama.withdraw(4000.0, "1234"));

        // 7. PIN change (invalid then valid)
        System.out.println("Change PIN wrong old: " + ama.changePin("0000", "5678"));
        System.out.println("Change PIN bad format: " + ama.changePin("1234", "12a4"));
        System.out.println("Change PIN valid: " + ama.changePin("1234", "5678"));
        System.out.println("Withdraw with new PIN (200): " + ama.withdraw(200.0, "5678"));

        // 8. Invalid phone number caught
        try {
            new MoMoWallet("Kofi Badu", "1241234567", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }

        System.out.println("\nFinal Wallets:");
        System.out.println(ama + " | txCount=" + ama.getTransactionCount());
        System.out.println(kwame + " | txCount=" + kwame.getTransactionCount());
    }
}