/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CruiseCompany;

/**
 *
 * @author brigh
 */
public class Standard extends Cabin{
    // Data fields
    private boolean hasSeaView;
    
    // Constructor
    public Standard(int cabinNumber, boolean hasSeaView){
        super(cabinNumber, 6); // Calls the Cabin contructor 
        this.hasSeaView = hasSeaView;
    }
    
    // Getter
    public boolean isHasSeaView() {
        return hasSeaView;
    }
    
    // Required by abstract Cabin class
    @Override
    public String getCabinType() {
        return "Standard";
    }
}
