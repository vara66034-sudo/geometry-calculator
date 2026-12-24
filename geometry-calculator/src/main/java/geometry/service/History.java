package geometry.service;

import geometry.model.CalculationResult;
import geometry.exception.EmptyHistoryException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

public class History {
    private final ArrayList<CalculationResult> results =
            new ArrayList<>();

    private final HistoryStorage storage = new HistoryStorage();

    private boolean storageAvailable = true;

    public History() {
        try {
            results.addAll(storage.load());

        } catch (IOException e) {
            storageAvailable = false;
            System.out.println("Ошибка загрузки истории: "
                    + e.getMessage());
            System.out.println("Сохранение в файл отключено.");
        }
    }

    public void addResult(CalculationResult result) {
        results.add(result);
        saveHistory();
    }

    public void showHistory() {
        if (results.isEmpty()) {
            System.out.println("История вычислений пуста.");
            return;
        }

        for (CalculationResult result : results) {
            System.out.println(result);
        }
    }

    public void sortHistory() throws EmptyHistoryException {
        if (results.isEmpty()) {
            throw new EmptyHistoryException(
                    "Невозможно отсортировать пустую историю");
        }

        Collections.sort(results);
        saveHistory();
    }

    public void clearHistory() {
        results.clear();
        saveHistory();
    }

    private void saveHistory() {
        if (!storageAvailable) {
            System.out.println("История изменена только в памяти.");
            return;
        }

        try {
            storage.save(results);

        } catch (IOException e) {
            System.out.println("Ошибка сохранения истории: "
                    + e.getMessage());
        }
    }
}