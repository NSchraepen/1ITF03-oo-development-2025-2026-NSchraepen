package tm.itbachelors.projectclassiccars.model;

// Niels Schraepen - r0965634

import java.util.ArrayList;

public class Car {

    // --- ATTRIBUTES ---
    private String brand;
    private String type;
    private int kilometers;
    private String photo;
    private ArrayList<Maintenance> maintenances = new ArrayList<>();



    // --- CONSTRUCTOR ---

    public Car(String brand, String type) {
        this.brand = brand;
        this.type = type;
    }



    // ---GETTERS & SETTERS ---

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getKilometers() {
        return kilometers;
    }

    //if value is lower then current do nothing
    public void setKilometers(int kilometers) {
        if (kilometers > this.kilometers) {
            this.kilometers = kilometers;
        }
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public ArrayList<Maintenance> getMaintenances() {
        return maintenances;
    }

    // --- GET NAME ---
    public String getName() {
        return brand + " - " + type;
    }



    // --- MAINTENANCE ---

    // returns amount of maintenances on the list
    public int getNumberOfMaintenances() {
        return maintenances.size();
    }

    // adds maintenance to the list
    public void addMaintenance(Maintenance maintenance) {
        maintenances.add(maintenance);
    }

    //searches maintenance by type
    public Maintenance searchMaintenanceByType(String type) {
        for (Maintenance m : maintenances) {
            if (m.getType().equals(type)) {
                return m;
            }
        }
        return null;
    }



    // --- REGISTER OWNER ---

    //generates a code and binds it to the owner
    public void registerOwner(Owner owner) {
        String code = brand.substring(0,2).toUpperCase()
                    + "_"
                    + type.substring(0,2).toUpperCase()
                    + "_"
                    + kilometers;
        owner.setCarCode(code);
    }



    // --- TO STRING ---

    @Override
    public String toString() {
        return "Car: " + getName() + " | Km: " + kilometers + " | Maintenance: " + getNumberOfMaintenances();
    }
}

