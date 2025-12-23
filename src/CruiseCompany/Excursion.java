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
public class Excursion implements Displayable { // Implements the Displayable interface by using displayInfo()
    // Data fields
    private String day;
    private Port port;
    private int maxPassengers;
    private ArrayList<Passenger> passengers;
    
    // Constructor
    public Excursion(String day, Port port, int maxPassengers){
        this.day = day;
        this.port = port;
        this.maxPassengers = maxPassengers;
        passengers = new ArrayList<>();
    }
    
    // Getters
    public String getDay() {
        return day;
    }

    public Port getPort() {
        return port;
    }

    public int getMaxPassengers() {
        return maxPassengers;
    }

    public ArrayList<Passenger> getPassengers() {
        return passengers;
    }
    
    // Adds a passenger to the passengers list
    public void addPassenger(Passenger pass){
        passengers.add(pass);
    }
    
    // Remove passenger from the list
    public void removePassenger(Passenger pass){
        passengers.remove(pass);
    }
    
    // Returns the available spaces for the excursion
    public int spacesLeft(){
        return maxPassengers - passengers.size();
    }
    
    // Replacing toString() with displayInfo()
    @Override
    public String displayInfo(){
        StringBuilder sb = new StringBuilder();

        String status = (spacesLeft() > 0) ? spacesLeft() + "" : "Fully booked";
        
        sb.append(" Port name: ").append(port.getName()).append("\n");
        sb.append(String.format(" Day of the week: %s\n", day));
        sb.append(String.format(" Available spaces: %s\n", status));
        
        return sb.toString();
    }
}
