package com.epam.assessment.cars.domain;

public abstract class Car {
    protected Model model;
    protected String licensePlate;
    protected int distanceDriven;

    public Car(Model model, String licensePlate) {
        this.model = model;
        this.licensePlate = licensePlate;
        this.distanceDriven = 0;
    }

    public Model getModel() {
        return model;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public int getDistanceDriven() {
        return distanceDriven;
    }

    public abstract void drive(int distance);
}