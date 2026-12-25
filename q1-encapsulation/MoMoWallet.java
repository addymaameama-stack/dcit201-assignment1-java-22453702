// Name: Addy Maame Ama Boakyewaa
// Student ID: 22453702
// Question 1

public class MoMoWallet {
    private final String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public static final double DAILY_LIMIT = 5000.00;

    private boolean allDigits(String text) {
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0");
        }
        if (phoneNumber.length() != 10) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0");
        }
        if (phoneNumber.charAt(0) != '0') {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0");
        }
        if (!allDigits(phoneNumber)) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0");
        }

        if (pin == null) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits");
        }
        if (pin.length() != 4) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits");
        }
        if (!allDigits(pin)) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        balance = 0.00;
        withdrawnToday = 0.00;
        transactionCount = 0;
    }

    public boolean deposit(double amount) {
        if (amount <= 0.00) {
            return false;
        }

        balance = balance + amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin)) {
            return false;
        }
        if (amount <= 0.00) {
            return false;
        }
        if (amount > balance) {
            return false;
        }
        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        balance = balance - amount;
        withdrawnToday = withdrawnToday + amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false;
        }
        if (!withdraw(amount, pin)) {
            return false;
        }

        to.deposit(amount);
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!pin.equals(oldPin)) {
            return false;
        }
        if (newPin == null) {
            return false;
        }
        if (newPin.length() != 4) {
            return false;
        }
        if (!allDigits(newPin)) {
            return false;
        }

        pin = newPin;
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return ownerName + " (" + getMaskedPhone() + "): GHS " + String.format("%.2f", balance);
    }
}