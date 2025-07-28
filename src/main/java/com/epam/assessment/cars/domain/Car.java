package com.epam.assessment.cars.domain;

public abstract class Car {
    public Car(String licensePlate, Model model) {
    }

    public abstract void drive(int distance);

    public int getDistanceDriven() {
        return 0;
    }
}
