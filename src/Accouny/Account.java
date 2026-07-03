package Accouny;

public class Account {

    private int balance;
    private int pin = 1234;

    public int checkBalance() {
        return balance;
    }

    public void deposit(int amount) {
        if (amount > 0) {
            balance = balance + amount;
        }
    }

    public void withdraw(int pin, int amount) {
        if (pin == this.pin && balance >= amount && amount > 0) {
            balance = balance - amount;
        }else throw new IllegalArgumentException("invalid pin");;
    }
}