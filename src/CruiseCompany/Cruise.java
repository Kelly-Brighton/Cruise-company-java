/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CruiseCompany;

import java.util.ArrayList;

/**
 *
 * @author brigh
 */
public class Cruise {
    // Data fields
    private String name;
    private Ship ship;
    private ArrayList<Passenger> passengers;
    private ArrayList<Excursion> excursions;
    
    // Constructor
    public Cruise(String name, Ship ship){
        this.name = name;
        this.ship = ship;
        passengers = new ArrayList<>();
        excursions = new ArrayList<>();
    }
    
    // Getters
    public String getName() {
        return name;
    }

    public Ship getShip() {
        return ship;
    }

    public ArrayList<Passenger> getPassengers() {
        return passengers;
    }

    public ArrayList<Excursion> getExcursions() {
        return excursions;
    }
    
    // Add passengers to the cruise
    public void addPassenger(Passenger pass){
        passengers.add(pass);
    }
    
    // Add an excursion
    public void addExcursion(Excursion ex){
        excursions.add(ex);
    }
    
    // Count passengers
    public int getPassengerCount() {
        return passengers.size();
    }

    // Get excursion by index
    public Excursion getExcursion(int index) {
        return excursions.get(index);
    }
}
