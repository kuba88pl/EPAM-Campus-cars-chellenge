package com.epam.assessment.cars.domain;

import java.io.Serializable;

public class Model implements Comparable<Model> {
    private String manufacturer;
    private String modelName;
    private int power;

    public Model(String manufacturer, String modelName, int power) {
        this.manufacturer = manufacturer;
        this.modelName = modelName;
        this.power = power;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public String getModelName() {
        return modelName;
    }

    public int getPower() {
        return power;
    }

    @Override
    public String toString() {
        return "Model{" +
                "manufacturer='" + manufacturer + '\'' +
                ", modelName='" + modelName + '\'' +
                ", power=" + power +
                '}';
    }

    @Override
    public int compareTo(Model other) {
        int cmp = this.manufacturer.compareTo(other.manufacturer);
        if (cmp != 0) return cmp;
        return this.modelName.compareTo(other.modelName);
    }
}
