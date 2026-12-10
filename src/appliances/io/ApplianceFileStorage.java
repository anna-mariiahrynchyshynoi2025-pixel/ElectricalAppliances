
package appliances.io;

import appliances.model.*;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ApplianceFileStorage {

    public void save(List<Appliance> appliances, String filePath)
            throws IOException {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(filePath))) {

            for (Appliance appliance : appliances) {
                String type = getType(appliance);
                String specificParameter = getSpecificParameter(appliance);

                String line = type + ";"
                        + appliance.getName() + ";"
                        + appliance.getManufacturer() + ";"
                        + appliance.getPower() + ";"
                        + appliance.getVoltage() + ";"
                        + specificParameter + ";"
                        + appliance.isPluggedIn();

                writer.write(line);
                writer.newLine();
            }
        }
    }

    public List<Appliance> load(String filePath) throws IOException {
        List<Appliance> appliances = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(filePath))) {

            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                try {
                    String[] parts = line.split(";", -1);

                    if (parts.length != 7) {
                        throw new IllegalArgumentException(
                                "Некоректний формат запису."
                        );
                    }

                    String type = parts[0];
                    String name = parts[1];
                    String manufacturer = parts[2];
                    int power = Integer.parseInt(parts[3]);
                    int voltage = Integer.parseInt(parts[4]);
                    String parameter = parts[5];
                    boolean pluggedIn = Boolean.parseBoolean(parts[6]);

                    Appliance appliance = createAppliance(
                            type, name, manufacturer,
                            power, voltage, parameter
                    );

                    appliance.setPluggedIn(pluggedIn);
                    appliances.add(appliance);

                } catch (RuntimeException e) {
                    throw new IOException(
                            "Помилка читання запису: " + line, e
                    );
                }
            }
        }

        return appliances;
    }

    private String getType(Appliance appliance) {
        if (appliance instanceof Refrigerator) return "REFRIGERATOR";
        if (appliance instanceof Microwave) return "MICROWAVE";
        if (appliance instanceof ElectricKettle) return "ELECTRIC_KETTLE";
        if (appliance instanceof AirConditioner) return "AIR_CONDITIONER";
        if (appliance instanceof Heater) return "HEATER";
        if (appliance instanceof VacuumCleaner) return "VACUUM_CLEANER";
        if (appliance instanceof WashingMachine) return "WASHING_MACHINE";
        if (appliance instanceof Television) return "TELEVISION";
        if (appliance instanceof AudioSystem) return "AUDIO_SYSTEM";

        throw new IllegalArgumentException(
                "Невідомий тип електроприладу."
        );
    }

    private String getSpecificParameter(Appliance appliance) {
        if (appliance instanceof Refrigerator) {
            return String.valueOf(
                    ((Refrigerator) appliance).getVolume()
            );
        }

        if (appliance instanceof Microwave) {
            return String.valueOf(
                    ((Microwave) appliance).getCapacity()
            );
        }

        if (appliance instanceof ElectricKettle) {
            return String.valueOf(
                    ((ElectricKettle) appliance).getCapacity()
            );
        }

        if (appliance instanceof AirConditioner) {
            return String.valueOf(
                    ((AirConditioner) appliance).getCoolingCapacityBtu()
            );
        }

        if (appliance instanceof Heater) {
            return String.valueOf(
                    ((Heater) appliance).getMaxTemperature()
            );
        }

        if (appliance instanceof VacuumCleaner) {
            return String.valueOf(
                    ((VacuumCleaner) appliance).getDustContainerCapacity()
            );
        }

        if (appliance instanceof WashingMachine) {
            return String.valueOf(
                    ((WashingMachine) appliance).getLoadCapacity()
            );
        }

        if (appliance instanceof Television) {
            return String.valueOf(
                    ((Television) appliance).getScreenSize()
            );
        }

        if (appliance instanceof AudioSystem) {
            return String.valueOf(
                    ((AudioSystem) appliance).getSpeakerCount()
            );
        }

        throw new IllegalArgumentException(
                "Невідомий тип електроприладу."
        );
    }

    private Appliance createAppliance(
            String type,
            String name,
            String manufacturer,
            int power,
            int voltage,
            String parameter
    ) {
        switch (type) {
            case "REFRIGERATOR":
                return new Refrigerator(
                        name, manufacturer, power, voltage,
                        Integer.parseInt(parameter)
                );

            case "MICROWAVE":
                return new Microwave(
                        name, manufacturer, power, voltage,
                        Integer.parseInt(parameter)
                );

            case "ELECTRIC_KETTLE":
                return new ElectricKettle(
                        name, manufacturer, power, voltage,
                        Double.parseDouble(parameter)
                );

            case "AIR_CONDITIONER":
                return new AirConditioner(
                        name, manufacturer, power, voltage,
                        Integer.parseInt(parameter)
                );

            case "HEATER":
                return new Heater(
                        name, manufacturer, power, voltage,
                        Integer.parseInt(parameter)
                );

            case "VACUUM_CLEANER":
                return new VacuumCleaner(
                        name, manufacturer, power, voltage,
                        Double.parseDouble(parameter)
                );

            case "WASHING_MACHINE":
                return new WashingMachine(
                        name, manufacturer, power, voltage,
                        Double.parseDouble(parameter)
                );

            case "TELEVISION":
                return new Television(
                        name, manufacturer, power, voltage,
                        Double.parseDouble(parameter)
                );

            case "AUDIO_SYSTEM":
                return new AudioSystem(
                        name, manufacturer, power, voltage,
                        Integer.parseInt(parameter)
                );

            default:
                throw new IllegalArgumentException(
                        "Невідомий тип: " + type
                );
        }
    }
}
