/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CruiseCompany;

/**
 *
 * @author brigh
 */
public class Suite extends Cabin{
    //Data field
    private boolean hasBalcony;
    
    // Constructor
    public Suite(int cabinNumber, boolean hasBalcony){
        super(cabinNumber, 4); // Calls the cabin contructor
        this.hasBalcony = hasBalcony;
    }

    //  Getter
    public boolean isHasBalcony() {
        return hasBalcony;
    }

    // Required by abstract Cabin class
    @Override
    public String getCabinType() {
        return "Suite";
    }
}
