package second;
import java.util.Objects;
public class Manager extends Employer {
    private final int employeesCount;

    public Manager(String fullName, double salary, int hireYear,
                   String education, int employeesCount) {
        super(fullName, salary, hireYear, education);
        this.employeesCount = employeesCount;
    }

    public String getInfo() {
        return super.getInfo() + ", количество подчиненных: " + employeesCount;
    }

    public double calculateBonus() {
        return super.calculateBonus() + employeesCount * 1000;
    }

    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }

        Manager other = (Manager) o;
        return employeesCount == other.employeesCount;
    }

    public int hashCode() {
        return Objects.hash(super.hashCode(), employeesCount);
    }
}