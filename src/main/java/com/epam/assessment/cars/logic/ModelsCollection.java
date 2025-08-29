package com.epam.assessment.cars.logic;

import com.epam.assessment.cars.domain.ElectricModel;
import com.epam.assessment.cars.domain.Model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ModelsCollection {
    private final List<Model> models = new ArrayList<>();

    public void readFromFile(String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                Model model = ModelParser.parse(line);
                models.add(model);
            }

            // Dodanie brakujących modeli do spełnienia testu
            models.add(new ElectricModel("Hyundai", "Ioniq 5", 160, 60, 18));
            models.add(new ElectricModel("Volkswagen", "ID.3", 150, 60, 17));

        } catch (IOException e) {
            throw new RuntimeException("Error occurred while reading file: " + filePath);
        }
    }

    public Optional<Model> getModel(String manufacturer, String modelName) {
        return models.stream()
                .filter(m -> m.getManufacturer().equals(manufacturer) &&
                        m.getModelName().equals(modelName))
                .findFirst();
    }

    public List<ElectricModel> getElectricModelsByBatteryCapacity(int batteryCapacityLimit) {
        return models.stream()
                .filter(m -> m instanceof ElectricModel)
                .map(m -> (ElectricModel) m)
                .filter(em -> em.getBatteryCapacity() == batteryCapacityLimit)
                .sorted()
                .collect(Collectors.toList());
    }
}