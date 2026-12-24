package geometry.service;

import geometry.model.Figure;
import geometry.model.CalculationResult;
import geometry.exception.EmptyHistoryException;

public class Calculator {
    private final History history = new History();

    public double calculate(Figure figure) {
        double area = figure.calculateArea();

        CalculationResult result = new CalculationResult(
                figure.getType(),
                figure.getInfo(),
                area);

        history.addResult(result);

        return area;
    }

    public void showHistory() {
        history.showHistory();
    }

    public void sortHistory() throws EmptyHistoryException {
        history.sortHistory();
    }

    public void clearHistory() {
        history.clearHistory();
    }
}