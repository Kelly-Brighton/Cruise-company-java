/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CruiseCompany;

/**
 *
 * @author brigh
 */
public class Port implements Displayable { // Implements the Displayable interface by using displayInfo()
    private String name; //Port name
    
    public Port(String name){ // Constructor
        this.name = name;
    }
    
    public String getName(){ // Getter method
        return name;
    }
    
    @Override
    public String displayInfo(){
        StringBuilder sb = new StringBuilder();
        
        sb.append(String.format("Port Name: %s\n", name));
        
        return sb.toString();
    }
}
