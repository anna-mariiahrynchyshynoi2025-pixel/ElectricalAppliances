package appliances.model;

public class PowerOutlet {
    private final int number;
    private Appliance connectedAppliance;

    public PowerOutlet(int number) {
        this.number = number;
        this.connectedAppliance = null;
    }

    public int getNumber() {
        return number;
    }

    public boolean isFree() {
        return connectedAppliance == null;
    }

    public Appliance getConnectedAppliance() {
        return connectedAppliance;
    }

    public void connect(Appliance appliance) {
        if (appliance == null) {
            throw new IllegalArgumentException("Електроприлад не може бути null.");
        }

        if (!isFree()) {
            throw new IllegalStateException("Розетка вже зайнята.");
        }

        if (appliance.isPluggedIn()) {
            throw new IllegalStateException("Прилад уже підключений.");
        }

        connectedAppliance = appliance;
        appliance.setPluggedIn(true);
    }

    public void disconnect() {
        if (connectedAppliance == null) {
            throw new IllegalStateException("Розетка вже вільна.");
        }

        connectedAppliance.setPluggedIn(false);
        connectedAppliance = null;
    }
}