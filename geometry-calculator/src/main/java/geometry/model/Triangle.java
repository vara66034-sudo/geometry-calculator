package geometry.model;
import geometry.exception.InvalidTriangleException;
import java.util.Objects;
public class Triangle extends Figure {
    private final double a;
    private final double b;
    private final double c;

    public Triangle(double a, double b, double c) {
        super(FigureType.TRIANGLE);

        if (!Double.isFinite(a) || !Double.isFinite(b)
                || !Double.isFinite(c)
                || a <= 0 || b <= 0 || c <= 0) {
            throw new IllegalArgumentException(
                    "Стороны должны быть положительными конечными числами");
        }

        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new InvalidTriangleException(
                    "Такого треугольника не существует");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double calculateArea() {
        double p = (a + b + c) / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    public String getInfo() {
        return super.getInfo() + ": стороны = "
                + a + ", " + b + ", " + c;
    }

    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }

        Triangle other = (Triangle) o;
        return Double.compare(a, other.a) == 0
                && Double.compare(b, other.b) == 0
                && Double.compare(c, other.c) == 0;
    }

    public int hashCode() {
        return Objects.hash(super.hashCode(), a, b, c);
    }
}