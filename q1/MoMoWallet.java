package q1;

import java.util.Locale;

public class MoMoWallet {
    private String ownerName;
    private final String  phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin){
        if (pin == null || !pin.matches("\\d{4}")){
            throw new IllegalArgumentException("Pin must be 4 digits");
        }
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")){
            throw new IllegalArgumentException("Phone number must begin with 0 and have 10 digits");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.balance = 0.0;
        this.pin = pin;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;

    }
    public boolean deposit(double amount){
        if (amount <= 0){
            return false;
        }
        balance += amount;
        transactionCount ++;
        return true;
    }
    public boolean withdraw(double amount, String pin){
        if (pin == null || !this.pin.equals(pin)) {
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
        balance-= amount;
        withdrawnToday += amount;
        transactionCount ++;
         return true;
    }
    public boolean transfer(MoMoWallet to, double amount, String pin){
         if (to == null || to == this ){
             return false;
         }
         if (!this.withdraw(amount, pin)){
             return false;
         }
         if (to.deposit(amount)){
             this.balance += amount;
             this.withdrawnToday -= amount;
             this.transactionCount --;
             return false;

         }
         return true;
    }
    public boolean changePin(String oldPin, String newPin){
        if (oldPin == null || !oldPin.equals(oldPin)){
            return  false;
        }
        if (newPin == null || !newPin.matches("\\d{4}")){
            return false;
        }
        this.pin = newPin;
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getWithdrawnToday() {
        return withdrawnToday;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public double getBalance() {
        return balance;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString(){
        return  String.format(Locale.US,"%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);

    }
}