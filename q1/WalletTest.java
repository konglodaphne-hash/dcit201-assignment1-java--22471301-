package q1;

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet Ama = new MoMoWallet("Ama Mensah", "0244678265","2233");
        MoMoWallet Kwaku = new MoMoWallet("Kwaku Sah", "0507630384", "3345");

        System.out.print("Valid Deposit(25)\n" + Ama.deposit(25.0));
        System.out.print("\nInvalid Deposit(-50)\n" + Ama.deposit(-50.0));
        System.out.print("\nInvalid Deposit(0)\n" + Ama.deposit(0.00));

        System.out.print("\nWithdraw 200 with valid pin\n" + Ama.withdraw(200.00, "2233"));
        System.out.print("\nWithdraw 500 with invalid pin\n" + Ama.withdraw(500.00, "2121"));

        System.out.print("\nTransfer 300 to Kwaku\n " + Ama.transfer(Kwaku, 300.00, "2233"));
        System.out.print("\nTransfer to self\n" + Ama.transfer(Ama,45.00, "2233"));

        System.out.print("\nWithdraw 9999 (exceeds)\n" + Ama.withdraw(9999, "2233"));
        System.out.print("\nWithdraw 4500(breaks daily limit)\n" + Ama.withdraw(4500, "2233"));

        System.out.print("\nChange PIN(Invalid old pin)\n" + Ama.changePin("0000", "4455"));
        System.out.print("\nChange PIN(Invalid new Pin)\n" + Ama.changePin("2233","45678"));
        System.out.print("\nChange PIN (Valid)\n" + Ama.changePin("2233", "4455"));

        try {
            new MoMoWallet("Kwaku Sah", "0507630384", "3345");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone number: " + e.getMessage());
        }

        System.out.print("\n--- Final Wallets ---\n");
        System.out.print(Ama + " | Txns: " + Ama.getTransactionCount());
        System.out.print(Kwaku + " | Txns: " + Kwaku.getTransactionCount());
    }


}
