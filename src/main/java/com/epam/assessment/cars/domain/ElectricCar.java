package com.epam.assessment.cars.domain;

public class ElectricCar extends Car {
    private int batteryLevel; // w kWh

    public ElectricCar(String licensePlate, ElectricModel model, int batteryLevel) {
        super(model, licensePlate);
        this.batteryLevel = batteryLevel;
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }

    @Override
    public void drive(int distance) {
        if (distance <= 0) {
            throw new IllegalArgumentException("Dystans musi być dodatni.");
        }

        ElectricModel electricModel = (ElectricModel) getModel();
        double energyPerKm = electricModel.getEnergyConsumption() / 100.0;
        double totalEnergyUsed = energyPerKm * distance;
        int energyUsedRounded = (int) Math.round(totalEnergyUsed);

        if (batteryLevel - energyUsedRounded < 0) {
            throw new IllegalStateException("Brak wystarczającej ilości energii w baterii.");
        }

        batteryLevel -= energyUsedRounded;
        distanceDriven += distance;

        // ✅ Formatowany output zgodny z wymaganiami
        System.out.println("Driving for " + distance + " km");
        System.out.println("    Odometer: " + distanceDriven + " km");
        System.out.println("    Consumption: " + energyUsedRounded + " kWh");
        System.out.println("    Battery level: " + batteryLevel + " kWh");
    }

    public void simulate() {
        System.out.println("Simulating " + model.getManufacturer() + " " + model.getModelName() + " driving...");
    }
}