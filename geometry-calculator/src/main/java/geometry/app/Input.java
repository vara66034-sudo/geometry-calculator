package geometry.app;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Input {
    private final Scanner scanner = new Scanner(System.in);

    public int getMenuChoice() {
        while (true) {
            try {
                int choice = scanner.nextInt();
                if (choice >= 0 && choice <= 8) {
                    return choice;
                }
                System.out.print("Введите число от 0 до 8: ");
            } catch (InputMismatchException e) {
                System.out.print("Ошибка: введите целое число: ");
                scanner.next();
            }
        }
    }

    public double[] readValues(int n) {
        double[] values = new double[n];
        for (int i = 0; i < n; i++) {
            while (true) {
                try {
                    values[i] = scanner.nextDouble();
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("Ошибка: введите число.");
                    scanner.next();
                }
            }
        }
        return values;
    }
    public void close() {
        scanner.close();
    }
}