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
public abstract class Cabin {   // <-- made abstract
    // Data fields
    private int cabinNumber;
    private int maxCapacity;
    private ArrayList<Passenger> passengers;
    
    //Constructor
    public Cabin(int cabinNumber, int maxCapacity){
        this.cabinNumber = cabinNumber;
        this.maxCapacity = maxCapacity;
        passengers = new ArrayList<>();
    }

    // This will implemented by subclasses (Suite / Standard)
    public abstract String getCabinType(); 

    // Getters
    public int getCabinNumber() {
        return cabinNumber;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public ArrayList<Passenger> getPassengers() {
        return passengers;
    }
    
    // Methods to add and remove passenger from a cabin
    public void addPassenger(Passenger pass){
        passengers.add(pass);
    }
    
    public void removePassenger(Passenger pass){
        passengers.remove(pass);
    }
    
    // Methods to check whether the cabins are in full capacity or not
    public boolean isFull(){
        return passengers.size() == maxCapacity;
    }
    
    public boolean isEmpty(){
        return passengers.isEmpty();
    }
}
