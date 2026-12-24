package second;
import java.util.Objects;
public class Employer {
    private final String fullName;
    private final double salary;
    private final int hireYear;
    private final String education;

    public Employer(String fullName, double salary, int hireYear, String education) {
        this.fullName = fullName;
        this.salary = salary;
        this.hireYear = hireYear;
        this.education = education;
    }

    public int calculateExperience() {
        return 2026 - hireYear;
    }

    public double calculateBonus() {
        return salary * 0.1;
    }

    public String getInfo() {
        return "ФИО: " + fullName
                + ", зарплата: " + salary
                + ", год трудоустройства: " + hireYear
                + ", образование: " + education;
    }

    public String toString() {
        return getInfo();
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        Employer other = (Employer) o;

        return Objects.equals(fullName, other.fullName)
                && Double.compare(salary, other.salary) == 0
                && hireYear == other.hireYear
                && Objects.equals(education, other.education);
    }

    public int hashCode() {
        return Objects.hash(fullName, salary, hireYear, education);
    }
}