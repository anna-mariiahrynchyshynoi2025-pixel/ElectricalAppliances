package appliances.model;

public class AudioSystem extends EntertainmentAppliance {

    private int speakerCount;

    public AudioSystem(String name, String manufacturer,
                       int power, int voltage, int speakerCount) {
        super(name, manufacturer, power, voltage);
        this.speakerCount = speakerCount;
    }

    public int getSpeakerCount() {
        return speakerCount;
    }

    public void setSpeakerCount(int speakerCount) {
        this.speakerCount = speakerCount;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", кількість колонок: " + speakerCount;
    }
}