package appliances.model;

public abstract class Appliance {
    private String name;
    private String manufacturer;
    private int power;
    private int voltage;
    private boolean pluggedIn;

    public Appliance(String name, String manufacturer, int power, int voltage) {
        this.name = name;
        this.manufacturer = manufacturer;
        this.power = power;
        this.voltage = voltage;
        this.pluggedIn = false;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public int getPower() {
        return power;
    }

    public void setPower(int power) {
        this.power = power;
    }

    public int getVoltage() {
        return voltage;
    }

    public void setVoltage(int voltage) {
        this.voltage = voltage;
    }

    public boolean isPluggedIn() {
        return pluggedIn;
    }

    public void setPluggedIn(boolean pluggedIn) {
        this.pluggedIn = pluggedIn;
    }

    public abstract String getCategory();

    @Override
    public String toString() {
        return "Назва: " + name
                + ", виробник: " + manufacturer
                + ", потужність: " + power + " Вт"
                + ", напруга: " + voltage + " В"
                + ", стан: " + (pluggedIn ? "підключений" : "відключений")
                + ", категорія: " + getCategory();
    }
}
