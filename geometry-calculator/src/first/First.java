package first;
public class First {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount("Варвара", 1000);
        BankAccount account2 = new BankAccount("Анна", 2000);

        System.out.println("Счет 1: " + account1);
        System.out.println("Счет 2: " + account2);

        account1.deposit(500);
        System.out.println("Счет 1 после пополнения: " + account1);

        account1.withdraw(300);
        System.out.println("Счет 1 после снятия: " + account1);

        account2.deposit(1000);
        System.out.println("Счет 2 после пополнения: " + account2);

        account2.withdraw(500);
        System.out.println("Счет 2 после снятия: " + account2);
    }
}