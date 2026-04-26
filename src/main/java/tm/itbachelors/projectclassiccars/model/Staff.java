package tm.itbachelors.projectclassiccars.model;

// Niels Schraepen - r0965634

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Staff extends Person {

    // --- ATTRIBUTES ---
    private LocalDate startDate;
    private  boolean senior;



    // --- CONSTRUCTOR ---
    public Staff(String firstName, String surname) {
        super(firstName, surname);
        this.startDate = LocalDate.now();
    }



    // --- GETTERS & SETTERS ---
    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public boolean isSenior() {
        return senior;
    }

    public void setSenior(boolean senior) {
        this.senior = senior;
    }

    // --- TO STRING ---
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        String seniorLabel = senior ? "Senior staff member " : "Staff member ";

        if (startDate == null) return seniorLabel + super.toString();
        return seniorLabel + super.toString() + " is employed since " + startDate.format(formatter);
    }
}