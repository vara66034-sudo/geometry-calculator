package second;
public class Second {
    public static void main(String[] args) {
        Developer dev = new Developer(
                "Иванов Алексей Сергеевич", 120000, 2021, "Высшее", 4);

        Teacher teacher = new Teacher(
                "Смирнова Анна Олеговна", 60000, 2016, "Высшее", "Математика");

        Manager manager = new Manager(
                "Орлов Максим Андреевич", 90000, 2022, "Высшее", 8);

        Employer[] employees = {dev, teacher, manager};

        for (Employer employee : employees) {
            System.out.println(employee.getInfo());
            System.out.println("Стаж: " + employee.calculateExperience() + " лет");
            System.out.println("Бонус: " + employee.calculateBonus() + " руб.");
            System.out.println();
        }

        Developer dev2 = new Developer(
                "Иванов Алексей Сергеевич", 120000, 2021, "Высшее", 4);

        System.out.println("Информация об объекте:");
        System.out.println(dev);

        System.out.println("\nСравнение объектов:");
        System.out.println(dev.equals(dev2));
        System.out.println(dev.equals(teacher));

        System.out.println("\nХеш-коды:");
        System.out.println(dev.hashCode());
        System.out.println(dev2.hashCode());
    }
}