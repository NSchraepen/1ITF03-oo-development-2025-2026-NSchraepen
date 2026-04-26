package tm.itbachelors.projectclassiccars.model;

// Niels Schraepen - r0965634

public class Person {

    // --- ATTRIBUTES ---
    private String firstName;
    private  String surname;



    // --- CONSTRUCTOR ---
    public Person() {
    }

    public Person(String firstName, String surname) {
        this.firstName = firstName;
        this.surname = surname;
    }



    // --- GETTERS & SETTERS ---
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getSurName() {
        return surname;
    }

    public void setSurName(String surname) {
        this.surname = surname;
    }



    // --- TO STRING ---
    // converts to caps
    @Override
    public String toString() {
        return surname.toUpperCase() + " " + firstName;
    }
}