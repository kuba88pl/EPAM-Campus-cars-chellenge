package com.epam.assessment.cars.domain;

public class ElectricCar extends Car {
    public ElectricCar(String licensePlate, ElectricModel electricModel, int batteryLevel) {
        super(licensePlate, electricModel);
    }

    @Override
    public void drive(int distance) {
    }

    public int getBatteryLevel() {
        return 0;
    }
}
