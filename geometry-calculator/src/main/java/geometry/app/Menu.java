package geometry.app;

import geometry.model.Figure;
import geometry.model.FigureType;
import geometry.model.Triangle;
import geometry.model.Rectangle;
import geometry.model.Circle;
import geometry.service.Calculator;
import geometry.exception.EmptyHistoryException;
import geometry.exception.InvalidTriangleException;

public class Menu {
    private final Input input = new Input();
    private final Calculator calculator = new Calculator();

    public void run() {
        boolean isRunning = true;

        while (isRunning) {
            showMenu();
            int choice = input.getMenuChoice();

            switch (choice) {
                case 1 -> calculateFigure(FigureType.TRIANGLE);
                case 2 -> calculateFigure(FigureType.RECTANGLE);
                case 3 -> calculateFigure(FigureType.CIRCLE);
                case 4 -> calculator.showHistory();
                case 5 -> sortHistory();
                case 6 -> showProgramInfo();
                case 7 -> showDeveloperInfo();
                case 8 -> clearHistory();
                case 0 -> {
                    System.out.println("Программа завершена.");
                    isRunning = false;
                }
            }
        }

        input.close();
    }

    private void showMenu() {
        System.out.println("\nГлавное меню:");
        System.out.println("1. Вычислить площадь треугольника");
        System.out.println("2. Вычислить площадь прямоугольника");
        System.out.println("3. Вычислить площадь круга");
        System.out.println("4. Показать историю вычислений");
        System.out.println("5. Отсортировать историю по площади");
        System.out.println("6. Информация о программе");
        System.out.println("7. Информация о разработчике");
        System.out.println("8. Очистить историю");
        System.out.println("0. Выход");
        System.out.print("Выберите пункт: ");
    }

    private void calculateFigure(FigureType type) {
        while (true) {
            try {
                Figure figure = createFigure(type);
                output(figure);
                break;

            } catch (IllegalArgumentException | InvalidTriangleException e) {
                System.out.println(e.getMessage());
                System.out.println("Повторите ввод.");

            }
        }
    }

    private Figure createFigure(FigureType type) {
        switch (type) {
            case TRIANGLE:
                System.out.println("Введите три стороны треугольника:");
                double[] sides = input.readValues(3);

                return new Triangle(
                        sides[0], sides[1], sides[2]);

            case RECTANGLE:
                System.out.println("Введите длину и ширину:");
                double[] sizes = input.readValues(2);

                return new Rectangle(sizes[0], sizes[1]);

            case CIRCLE:
                System.out.println("Введите радиус:");
                double[] values = input.readValues(1);

                return new Circle(values[0]);

            default:
                throw new IllegalArgumentException(
                        "Неизвестный тип фигуры");
        }
    }

    private void output(Figure figure) {
        double area = calculator.calculate(figure);

        System.out.println(figure);
        System.out.println("Площадь: " + area);
    }

    private void sortHistory() {
        try {
            calculator.sortHistory();

            System.out.println("История по возрастанию площади:");
            calculator.showHistory();

        } catch (EmptyHistoryException e) {
            System.out.println(e.getMessage());
        }
    }

    private void clearHistory() {
        System.out.println("Очистить историю вычислений?");
        System.out.println("1. Да");
        System.out.println("0. Нет");

        int choice = input.getMenuChoice();

        if (choice == 1) {
            calculator.clearHistory();
            System.out.println("История в памяти очищена.");
        } else {
            System.out.println("Очистка отменена.");
        }
    }

    private void showProgramInfo() {
        System.out.println("\nО программе");
        System.out.println("Программа вычисляет площади геометрических фигур.");
        System.out.println("Треугольник: по формуле Герона.");
        System.out.println("Прямоугольник: произведение длины и ширины.");
        System.out.println("Круг: число Пи, умноженное на квадрат радиуса.");
        System.out.println("Результаты сохраняются в файл history.json.");
        System.out.println("Доступна сортировка и очистка истории.");
    }

    private void showDeveloperInfo() {
        System.out.println("\nО разработчике");
        System.out.println("Разработчик: Андреева Варвара");
        System.out.println("Группа: РИ-250931");
    }
}