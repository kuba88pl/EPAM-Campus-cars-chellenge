package com.epam.assessment.cars.domain;

public class RegularModel extends Model {

    public RegularModel(String manufacturer, String modelName, int power, int engineDisplacement, double fuelConsumption) {
    }

    public int getEngineDisplacement() {
        return 0;
    }

    public double getFuelConsumption() {
        return 0.0;
    }

}
