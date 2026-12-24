package geometry.model;
public enum FigureType {
    TRIANGLE("Треугольник"),
    RECTANGLE("Прямоугольник"),
    CIRCLE("Круг");

    private final String name;
    FigureType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}