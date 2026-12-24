package geometry.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import geometry.model.CalculationResult;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class HistoryStorage {
    private final ObjectMapper mapper = new ObjectMapper();
    private final File file = new File("history.json");

    public void save(ArrayList<CalculationResult> results)
            throws IOException {

        mapper.writerWithDefaultPrettyPrinter()
                .writeValue(file, results);
    }

    public ArrayList<CalculationResult> load()
            throws IOException {

        if (!file.exists()) {
            return new ArrayList<>();
        }

        return mapper.readValue(
                file,
                new TypeReference<ArrayList<CalculationResult>>() {}
        );
    }
}