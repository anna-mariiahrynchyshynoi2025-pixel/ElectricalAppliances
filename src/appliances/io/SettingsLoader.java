package appliances.io;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class SettingsLoader {

    private int outletCount;
    private String dataFile;

    public void loadSettings(String configPath) throws IOException {
        Properties properties = new Properties();

        try (FileInputStream input =
                     new FileInputStream(configPath)) {
            properties.load(input);
        }

        outletCount = Integer.parseInt(
                properties.getProperty("outletCount", "5")
        );

        dataFile = properties.getProperty(
                "dataFile", "appliances.txt"
        );

        if (outletCount < 1) {
            throw new IllegalArgumentException(
                    "Кількість розеток має бути більшою за 0."
            );
        }

        if (dataFile.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Шлях до файлу даних не може бути порожнім."
            );
        }
    }

    public int getOutletCount() {
        return outletCount;
    }

    public String getDataFile() {
        return dataFile;
    }
}