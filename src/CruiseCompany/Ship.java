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
public class Ship {
    // Data fields
    private String name;
    private ArrayList<Cabin> cabins;
    
    // Constructors
    public Ship(String name){
        this.name = name;
        cabins = new ArrayList<>();
    }

    // Getters
    public String getName() {
        return name;
    }

    // Holds the cabins of the ship
    public ArrayList<Cabin> getCabins() {
        return cabins;
    }
    
    // Returns empty cabins
    public ArrayList<Cabin> vacantCabins(){
        ArrayList<Cabin> cabins1 = new ArrayList<>();
        
        for(Cabin cabin : cabins){
            if(cabin.getPassengers().isEmpty()){
                cabins1.add(cabin);
            }
        }
        
        return cabins1;
    }
}
