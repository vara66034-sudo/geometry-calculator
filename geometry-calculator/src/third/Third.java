package third;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Third {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        boolean isRunning = true;

        while (isRunning) {
            showMenu();
            int choice = getValidMenuChoice();

            switch (choice) {
                case 1 -> calculateTriangle();
                case 2 -> calculateRectangle();
                case 3 -> calculateCircle();
                case 4 -> showExamples();
                case 5 -> showProgramInfo();
                case 6 -> showDeveloperInfo();
                case 7 -> {
                    System.out.println("Программа завершена.");
                    isRunning = false;
                }
            }
        }
        scanner.close();
    }

    static void showMenu() {
        System.out.println("\nГлавное меню:");
        System.out.println("1. Вычислить площадь треугольника");
        System.out.println("2. Вычислить площадь прямоугольника");
        System.out.println("3. Вычислить площадь круга");
        System.out.println("4. Демонстрация работы с объектами");
        System.out.println("5. Информация о программе");
        System.out.println("6. Информация о разработчике");
        System.out.println("7. Выход");
        System.out.print("Выберите пункт: ");
    }

    static int getValidMenuChoice() {
        while (true) {
            try {
                int choice = scanner.nextInt();
                if (choice >= 1 && choice <= 7) {
                    return choice;
                }
                System.out.print("Введите число от 1 до 7: ");
            } catch (InputMismatchException e) {
                System.out.print("Ошибка! Введите число от 1 до 7: ");
                scanner.nextLine();
            }
        }
    }

    static double[] input(int n) {
        double[] values = new double[n];
        for (int i = 0; i < n; i++) {
            while (!scanner.hasNextDouble()) {
                System.out.println("Ошибка: введите число.");
                scanner.next();
            }
            values[i] = scanner.nextDouble();
        }
        return values;
    }

    static void calculateTriangle() {
        while (true) {
            System.out.println("Введите три стороны треугольника:");
            double[] sides = input(3);
            try {
                Figure figure = new Triangle(
                        sides[0], sides[1], sides[2]);
                output(figure);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                System.out.println("Повторите ввод.");
            }
        }
    }

    static void calculateRectangle() {
        while (true) {
            System.out.println("Введите длину и ширину:");
            double[] sides = input(2);
            try {
                Figure figure = new Rectangle(sides[0], sides[1]);
                output(figure);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                System.out.println("Повторите ввод.");
            }
        }
    }

    static void calculateCircle() {
        while (true) {
            System.out.println("Введите радиус:");
            double[] values = input(1);
            try {
                Figure figure = new Circle(values[0]);
                output(figure);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                System.out.println("Повторите ввод.");
            }
        }
    }

    static void output(Figure figure) {
        System.out.println(figure);
        System.out.println("Площадь: " + figure.calculateArea());
    }

    static void showExamples() {
        Figure figure = new Triangle(3, 4, 5);

        System.out.println("\nПеременная родительского типа:");
        output(figure);
        Triangle t1 = new Triangle(3, 4, 5);
        Rectangle r1 = new Rectangle(4, 6);
        Circle c1 = new Circle(3);

        Figure[] figures = {t1, r1, c1};
        System.out.println("\nМассив фигур:");

        for (Figure f : figures) {
            output(f);
            System.out.println();
        }

        Triangle t2 = new Triangle(3, 4, 5);

        System.out.println("Сравнение объектов:");
        System.out.println(t1.equals(t2));
        System.out.println(t1.equals(r1));

        System.out.println("\nХеш-коды:");
        System.out.println(t1.hashCode());
        System.out.println(t2.hashCode());

        System.out.println("\nПроверка ошибок:");

        try {
            Figure bad = new Triangle(1, 2, 5);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    static void showProgramInfo() {
        System.out.println("\nО программе");
        System.out.println("Программа вычисляет площади геометрических фигур.");
        System.out.println("Треугольник: по формуле Герона.");
        System.out.println("Прямоугольник: произведение длины и ширины.");
        System.out.println("Круг: число Пи, умноженное на квадрат радиуса.");
    }

    static void showDeveloperInfo() {
        System.out.println("\nО разработчике");
        System.out.println("Разработчик: Андреева Варвара");
        System.out.println("Группа: РИ-250931");
    }
}
