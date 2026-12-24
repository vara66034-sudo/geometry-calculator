package geometry.model;
import java.util.Objects;
public class Circle extends Figure {
    private final double radius;

    public Circle(double radius) {
        super(FigureType.CIRCLE);

        if (!Double.isFinite(radius) || radius <= 0) {
            throw new IllegalArgumentException(
                    "Радиус должен быть положительным конечным числом");
        }
        this.radius = radius;
    }

    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    public String getInfo() {
        return super.getInfo() + ": радиус = " + radius;
    }

    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        Circle other = (Circle) o;
        return Double.compare(radius, other.radius) == 0;
    }

    public int hashCode() {
        return Objects.hash(super.hashCode(), radius);
    }
}