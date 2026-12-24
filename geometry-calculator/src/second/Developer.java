package second;
import java.util.Objects;
public class Developer extends Employer {
    private final int projects;

    public Developer(String fullName, double salary, int hireYear,
                     String education, int projects) {
        super(fullName, salary, hireYear, education);
        this.projects = projects;
    }

    public String getInfo() {
        return super.getInfo() + ", количество проектов: " + projects;
    }

    public double calculateBonus() {
        return super.calculateBonus() + projects * 2000;
    }

    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }

        Developer other = (Developer) o;
        return projects == other.projects;
    }

    public int hashCode() {
        return Objects.hash(super.hashCode(), projects);
    }
}
