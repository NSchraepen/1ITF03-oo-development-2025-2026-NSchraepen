package tm.itbachelors.projectclassiccars.model;

// Niels Schraepen - r0965634

public class Maintenance {

    // --- ATTRIBUTES ---
    private String type;
    private int duration;
    private double hourlyRate;
    private Staff responsible;



    // --- CONSTRUCTOR ---
    public Maintenance(String type, int duration, double hourlyRate) {
        this.type = type;
        this.duration = duration;
        this.hourlyRate = hourlyRate;
    }

    public Maintenance(String type) {
        this.type = type;
    }


    // GETTERS & SETTERS
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public Staff getResponsible() {
        return responsible;
    }

    public void setResponsible(Staff responsible) {
        this.responsible = responsible;
    }



    // --- Price Calculation ---
    public double getPrice() {
        return hourlyRate * duration / 60.0;
    }



    // --- TO STRING ---
    @Override
    public String toString() {
        return "Maintenance: " + type + " | Duration: " + duration + " min | Price: " + getPrice();
    }
}
