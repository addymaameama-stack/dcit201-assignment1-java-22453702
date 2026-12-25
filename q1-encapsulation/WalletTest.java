// Name: Addy Maame Ama Boakyewaa
// Student ID: 22453702
// Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("Valid deposit: " + ama.deposit(8000.00));
        System.out.println("Invalid deposit: " + ama.deposit(-50.00));
        System.out.println("Wrong PIN withdrawal: " + ama.withdraw(100.00, "0000"));
        System.out.println("Successful withdrawal: " + ama.withdraw(200.00, "1234"));
        System.out.println("Transfer to Kofi: " + ama.transfer(kofi, 300.00, "1234"));
        System.out.println("More than balance: " + kofi.withdraw(1000.00, "5678"));
        System.out.println("Over daily limit: " + ama.withdraw(4600.00, "1234"));
        System.out.println("PIN change: " + ama.changePin("1234", "4321"));

        try {
            new MoMoWallet("Test User", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Error caught: " + e.getMessage());
        }

        System.out.println(ama);
        System.out.println(kofi);
    }
}