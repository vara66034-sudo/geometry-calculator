package geometry.model;
import java.util.Objects;
public class Rectangle extends Figure {
    private final double length;
    private final double width;

    public Rectangle(double length, double width) {
        super(FigureType.RECTANGLE);

        if (!Double.isFinite(length) || !Double.isFinite(width)
                || length <= 0 || width <= 0) {
            throw new IllegalArgumentException(
                    "Длина и ширина должны быть положительными конечными числами");
        }
        this.length = length;
        this.width = width;
    }

    public double calculateArea() {
        return length * width;
    }

    public String getInfo() {
        return super.getInfo() + ": длина = " + length
                + ", ширина = " + width;
    }

    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        Rectangle other = (Rectangle) o;
        return Double.compare(length, other.length) == 0
                && Double.compare(width, other.width) == 0;
    }

    public int hashCode() {
        return Objects.hash(super.hashCode(), length, width);
    }
}