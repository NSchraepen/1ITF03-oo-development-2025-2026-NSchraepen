package tm.itbachelors.projectclassiccars.model;

// Niels Schraepen - r0965634

import java.util.ArrayList;

//This extends the class Person meaning it inherits everything from Person
public class Owner extends Person{

    // --- ATTRIBUTES ---
    private String nationality;
    private String carCode;
    private int yearOfBirth;
    private ArrayList<String> wishList = new ArrayList<>();



    // --- CONSTRUCTOR ---
    // using super calls the constructor of Person to handle firstname and surname
    public Owner(String firstName, String surname) {
        super(firstName, surname);
        this.carCode = "undefined"; // always starts as undefined
    }



    // --- GETTERS & SETTERS ---
    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public String getCarCode() {
        return carCode;
    }

    public void setCarCode(String carCode) {
        this.carCode = carCode;
    }

    public int getYearOfBirth() {
        return yearOfBirth;
    }

    public void setYearOfBirth(int yearOfBirth) {
        this.yearOfBirth = yearOfBirth;
    }

    public ArrayList<String> getWishList() {
        return wishList;
    }



    // --- WISHLIST METHODS ---
    //returns True of a car was added false if the wishList is full (5 car max)
    public boolean addToWishList(String car) {
        if (wishList.size() < 5) {
            wishList.add(car);
            return true;
        }
        return false;
    }

    //returns how many cars are in the wishList
    public int getNumberOfWishes() {
        return wishList.size();
    }



    // --- TO  STRING ---
    @Override
    public String toString() {
        String nationalityPart = nationality != null ? " (" + nationality + ")" : " ()";
        return "Owner " + super.toString() + nationalityPart + " with car code " + carCode;
    }
}