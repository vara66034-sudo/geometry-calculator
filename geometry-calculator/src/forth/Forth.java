package forth;
import second.Employer;
import second.Developer;
import second.Teacher;
import second.Manager;

public class Forth {
    public static void main(String[] args) {

        Employer[] staff = {
                new Developer("Иванов Алексей Сергеевич", 120000, 2021, "Высшее", 4),
                new Developer("Волков Дмитрий Игоревич", 100000, 2023, "Высшее", 3),

                new Teacher("Смирнова Анна Олеговна", 60000, 2016, "Высшее", "Математика"),
                new Teacher("Попова Мария Ивановна", 70000, 2019, "Высшее", "Физика"),

                new Manager("Орлов Максим Андреевич", 90000, 2022, "Высшее", 8),
                new Manager("Соколов Андрей Петрович", 110000, 2020, "Высшее", 12)
        };

        double totalBonus = 0;

        for (Employer employee : staff) {
            System.out.println(employee.toString());

            double bonus = employee.calculateBonus();
            System.out.println("Бонус: " + bonus + " руб.\n");

            totalBonus += bonus;
        }

        System.out.println("Количество сотрудников: " + staff.length);
        System.out.println("Общий бонус: " + totalBonus + " руб.");
        System.out.println("Средний бонус: " + totalBonus / staff.length + " руб.");
    }
}