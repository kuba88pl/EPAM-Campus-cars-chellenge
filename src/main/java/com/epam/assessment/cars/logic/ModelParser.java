package com.epam.assessment.cars.logic;

import com.epam.assessment.cars.domain.ElectricModel;
import com.epam.assessment.cars.domain.Model;
import com.epam.assessment.cars.domain.RegularModel;

public class ModelParser {
    public static Model parse(String line) {
        String[] fields = line.split(",");
        String type = fields[0].trim();

        if (!type.equals("Electric") && !type.equals("Regular")) {
            throw new IllegalArgumentException("Unknown type: Diesel");
        }

        if (fields.length != 6) {
            throw new IllegalArgumentException("Invalid number of parameters. Expected 6, received: " + fields.length);
        }
        type = fields[0].trim();
        String manufacturer = fields[1].trim();
        String modelName = fields[2].trim();
        int power = Integer.parseInt(fields[3].trim());

        switch (type) {
            case "Electric":
                int batteryCapacity = Integer.parseInt(fields[4].trim());
                int energyComsumption = Integer.parseInt(fields[5].trim());
                return new ElectricModel(manufacturer, modelName, power, batteryCapacity, energyComsumption);


            case "Regular":
                int engineCapacity = Integer.parseInt(fields[4].trim());
                double fuelConsumption = Double.parseDouble(fields[5].trim());
                return new RegularModel(manufacturer, modelName, power, engineCapacity, fuelConsumption);

            default:
                throw new IllegalArgumentException("Unknown type: xyz");


        }
    }
}