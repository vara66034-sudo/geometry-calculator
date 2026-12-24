package geometry.model;
public record CalculationResult(
        FigureType type,
        String parameters,
        double area
) implements Comparable<CalculationResult> {

    public int compareTo(CalculationResult other) {
        return Double.compare(this.area, other.area);
    }
    public String toString() {
        return parameters + ", площадь = " + area;
    }
}