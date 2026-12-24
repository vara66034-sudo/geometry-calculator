package third;
import java.util.Objects;
public class Figure {
    private final String name;

    public Figure(String name) {
        this.name = name;
    }

    public double calculateArea() {
        return 0;
    }

    public String getInfo() {
        return name;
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

        Figure other = (Figure) o;
        return Objects.equals(name, other.name);
    }

    public int hashCode() {
        return Objects.hash(name);
    }
}
