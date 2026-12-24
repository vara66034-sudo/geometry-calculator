package geometry.model;
import java.util.Objects;
public abstract class Figure {
    private final FigureType type;

    public Figure(FigureType type) {
        this.type = type;
    }

    public FigureType getType() {
        return type;
    }

    public abstract double calculateArea();

    public String getInfo() {
        return type.getName();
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
        return type == other.type;
    }

    public int hashCode() {
        return Objects.hash(type);
    }
}