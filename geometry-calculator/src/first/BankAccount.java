package first;
public class BankAccount {
    private final String owner;
    private double balance;

    public BankAccount(String owner, double balance) {
        if (owner == null || owner.trim().isEmpty()) {
            throw new IllegalArgumentException("Владелец не указан");
        }

        if (balance < 0) {
            throw new IllegalArgumentException("Баланс не может быть отрицательным");
        }

        this.owner = owner;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма должна быть положительной");
        }

        this.balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма должна быть положительной");
        }

        if (amount > this.balance) {
            throw new IllegalArgumentException("Недостаточно средств");
        }

        this.balance -= amount;
    }

    public String toString() {
        return "BankAccount {owner = " + owner + ", balance = " + balance + "}";
    }
}