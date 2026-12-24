package second;
import java.util.Objects;
public class Teacher extends Employer {
    private String subject;

    public Teacher(String fullName, double salary, int hireYear,
                   String education, String subject) {
        super(fullName, salary, hireYear, education);
        this.subject = subject;
    }

    public String getInfo() {
        return super.getInfo() + ", предмет: " + subject;
    }

    public double calculateBonus() {
        return super.calculateBonus() + calculateExperience() * 500;
    }

    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }

        Teacher other = (Teacher) o;
        return Objects.equals(subject, other.subject);
    }

    public int hashCode() {
        return Objects.hash(super.hashCode(), subject);
    }
}