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
public class Passenger implements Displayable { // Implements the Displayable interface by using displayInfo()

    // Data fields
    private String name;
    private Cabin cabin;
    private ArrayList<Excursion> excursions;

    // Constructor
    public Passenger(String name) {
        this.name = name;
        excursions = new ArrayList<>();
    }

    // Getters
    public String getName() {
        return name;
    }

    public Cabin getCabin() {
        return cabin;
    }

    public ArrayList<Excursion> getExcursions() {
        return excursions;
    }

    // Setter for cabin
    public void setCabin(Cabin cabin) {
        this.cabin = cabin;
    }

    public void addExcursion(Excursion ex) {
        excursions.add(ex);
    }

    // Full detailed output
    @Override
    public String displayInfo() {
        StringBuilder sb = new StringBuilder();

        sb.append("Passenger name: ").append(name).append("\n");
        sb.append("Cabin number: ").append(cabin.getCabinNumber()).append("\n");
        sb.append("Cabin type: ").append(cabin.getCabinType()).append("\n");

        // Cabin mates
        sb.append("Passengers sharing cabin: ");

        ArrayList<Passenger> cabinPassengers = cabin.getPassengers();

        if (cabinPassengers.size() <= 1) {
            sb.append("None\n");
        } else {
            for (Passenger p : cabinPassengers) {
                if (!p.getName().equals(this.name)) {
                    sb.append(p.getName()).append(", ");
                }
            }
            sb.setLength(sb.length() - 2); // remove last comma+space
            sb.append("\n");
        }

        // Excursions booked
        sb.append("Excursions booked: ");
        if (excursions.isEmpty()) {
            sb.append("None\n");
        } else {
            for (Excursion e : excursions) {
                sb.append(e.getPort().getName())
                        .append(" (")
                        .append(e.getDay())
                        .append("), ");
            }
            sb.setLength(sb.length() - 2);
            sb.append("\n");
        }

        return sb.toString();
    }

}
