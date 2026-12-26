
/*
 * Name: [Owusu-Afari Lois Afaribea]
 * Student ID: 22457456
 * Question: 1 - Encapsulation
 */

public class WalletTest {

    public static void main(String[] args) {

        MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kojo Asante", "0551234567", "5678");

        System.out.println("DEPOSIT TESTS");
        System.out.println("Valid deposit: " + wallet1.deposit(7000));
        System.out.println("Invalid deposit: " + wallet1.deposit(-100));

        System.out.println("\nWITHDRAWAL TESTS");
        System.out.println("Wrong PIN: " + wallet1.withdraw(100, "0000"));
        System.out.println("Successful withdrawal: " + wallet1.withdraw(1000, "1234"));
        System.out.println("Withdrawal above balance: " + wallet1.withdraw(8000, "1234"));
        System.out.println("Withdrawal above daily limit: " + wallet1.withdraw(4001, "1234"));

        System.out.println("\nTRANSFER TESTS");
        System.out.println("Successful transfer: " + wallet1.transfer(wallet2, 500, "1234"));
        System.out.println("Transfer to null: " + wallet1.transfer(null, 100, "1234"));
        System.out.println("Transfer to same wallet: " + wallet1.transfer(wallet1, 100, "1234"));

        System.out.println("\nPIN CHANGE TEST");
        System.out.println("Change PIN: " + wallet1.changePin("1234", "4321"));

        System.out.println("\nINVALID PHONE TEST");
        try {
            MoMoWallet invalidWallet = new MoMoWallet("Test", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number was rejected.");
        }

        System.out.println("\nFINAL WALLET DETAILS");
        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("Wallet 1 transactions: " + wallet1.getTransactionCount());
        System.out.println("Wallet 2 transactions: " + wallet2.getTransactionCount());
    }
}
