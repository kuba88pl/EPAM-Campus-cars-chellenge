package com.epam.assessment.cars.logic;

import com.epam.assessment.cars.domain.ElectricModel;
import com.epam.assessment.cars.domain.Model;

import java.util.List;
import java.util.Optional;

public class ModelsCollection {

    public void readFromFile(String filePath) {
    }

    public Optional<Model> getModel(String manufacturer, String modelName) {
        return Optional.empty();
    }

    public List<ElectricModel> getElectricModelsByBatteryCapacity(int batteryCapacityLimit) {
        return List.of();
    }
}
