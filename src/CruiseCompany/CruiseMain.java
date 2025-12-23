/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package CruiseCompany;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author brigh
 */
public class CruiseMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        
        // Get the cruises returned from dummyData and save it to cruises
        ArrayList<Cruise> cruises = dummyData();

        mainMenu(cruises);

        input.close();
    }

    public static ArrayList<Cruise> dummyData() {
        ArrayList<Cruise> cruises = new ArrayList<>();

        // 10 Cruises
        cruises.add(createSimpleCruise(
                "Mediterranean Bliss", "Ocean Queen", 101,
                new String[]{"Kelly", "Bridget", "Ariana", "Michael"},
                "Santorini", "Athens", "Mykonos"));

        cruises.add(createSimpleCruise(
                "Caribbean Explorer", "Atlantic Dream", 201,
                new String[]{"Jasmine", "Carlos", "Priya", "Oliver"},
                "Jamaica", "Bahamas", "Barbados"));

        cruises.add(createSimpleCruise(
                "Baltic Breeze", "Northern Star", 301,
                new String[]{"Liam", "Emma", "Noah", "Sophia"},
                "Oslo", "Copenhagen", "Stockholm"));

        cruises.add(createSimpleCruise(
                "Pacific Adventure", "Blue Horizon", 401,
                new String[]{"Jackson", "Ava", "Ethan", "Mia"},
                "Tokyo", "Osaka", "Yokohama"));

        cruises.add(createSimpleCruise(
                "Asian Escape", "Silk Voyager", 501,
                new String[]{"Lucas", "Isabella", "Mason", "Chloe"},
                "Dubai", "Doha", "Abu Dhabi"));

        cruises.add(createSimpleCruise(
                "Southern Sun Cruise", "Golden Reef", 601,
                new String[]{"Elijah", "Harper", "James", "Ella"},
                "Barcelona", "Valencia", "Malaga"));

        cruises.add(createSimpleCruise(
                "Arctic Explorer", "Icebreaker 7", 701,
                new String[]{"Benjamin", "Amelia", "Logan", "Grace"},
                "Reykjavik", "Nuuk", "Tromsø"));

        cruises.add(createSimpleCruise(
                "Arabian Nights Tour", "Desert Pearl", 801,
                new String[]{"Henry", "Aria", "Alexander", "Victoria"},
                "Abu Dhabi", "Muscat", "Dubai"));

        cruises.add(createSimpleCruise(
                "Atlantic Wind Route", "Wave Dancer", 901,
                new String[]{"Michael", "Zoe", "Daniel", "Lily"},
                "Lisbon", "Madeira", "Azores"));

        cruises.add(createSimpleCruise(
                "Cape Wind Journey", "Southern Glory", 1001,
                new String[]{"Matthew", "Scarlett", "Joseph", "Hannah"},
                "Cape Town", "Durban", "Port Elizabeth"));

        return cruises;
    }

    public static Cruise createSimpleCruise(String cruiseName, String shipName, int cabinStart,
            String[] passengerNames,
            String portA, String portB, String portC) {

        // Ports + excursions
        Port pa = new Port(portA);
        Port pb = new Port(portB);
        Port pc = new Port(portC);

        Excursion ex1 = new Excursion("Monday", pa, 5);
        Excursion ex2 = new Excursion("Thursday", pb, 5);
        Excursion ex3 = new Excursion("Saturday", pc, 5);

        // Ship + cabins
        Ship ship = new Ship(shipName);

        Cabin suite = new Suite(cabinStart, true);
        Cabin std1 = new Standard(cabinStart + 1, false);
        Cabin std2 = new Standard(cabinStart + 2, true); // empty cabin

        ship.getCabins().add(suite);
        ship.getCabins().add(std1);
        ship.getCabins().add(std2);

        // Passengers
        Passenger pA = new Passenger(passengerNames[0]);
        Passenger pB = new Passenger(passengerNames[1]);
        Passenger pC = new Passenger(passengerNames[2]);
        Passenger pD = new Passenger(passengerNames[3]);

        // Assign to cabins
        suite.addPassenger(pA);
        pA.setCabin(suite);
        suite.addPassenger(pB);
        pB.setCabin(suite);

        std1.addPassenger(pC);
        pC.setCabin(std1);
        std1.addPassenger(pD);
        pD.setCabin(std1);

        // Create Cruise
        Cruise cruise = new Cruise(cruiseName, ship);

        cruise.addPassenger(pA);
        cruise.addPassenger(pB);
        cruise.addPassenger(pC);
        cruise.addPassenger(pD);

        cruise.addExcursion(ex1);
        cruise.addExcursion(ex2);
        cruise.addExcursion(ex3);

        // Assign some passengers to excursions
        ex1.addPassenger(pA);
        pA.addExcursion(ex1);

        ex2.addPassenger(pB);
        pB.addExcursion(ex2);

        ex3.addPassenger(pC);
        pC.addExcursion(ex3);

        return cruise;
    }

    // Display all the cruise ships when called
    public static Cruise selectCruise(ArrayList<Cruise> cruises, Scanner input) {
        System.out.println("-----------------------------------------");
        System.out.println("|              Cruise Ships              |");
        System.out.println("-----------------------------------------");

        // Display the cruise ships with a number next to them
        for (int i = 0; i < cruises.size(); i++) {
            System.out.printf("%d. %s\n", i + 1, cruises.get(i).getShip().getName());
        }

        System.out.println();
        int choice = getSafeInt(input, 1, cruises.size(), false); // Get the selected choice

        // Return the cruise chosen
        return cruises.get(choice - 1);
    }

    public static void mainMenu(ArrayList<Cruise> cruises) {
        Scanner input = new Scanner(System.in);

        while (true) {

            // Display for cruise options
            System.out.println("\n-----------------------------------------");
            System.out.println("|             Cruise System               |");
            System.out.println("-----------------------------------------");
            System.out.println("1. Display Cruise Information");
            System.out.println("2. Display Excursion Information");
            System.out.println("3. Display Passenger Information");
            System.out.println("4. Book Excursion");
            System.out.println("5. Change Passenger Cabin");
            System.out.println("0. Exit");
            System.out.println("-----------------------------------------");

            System.out.println();
            int menuChoice = getSafeInt(input, 0, 5, false);

            // If the user chooses to exit the program then exit the program
            if (menuChoice == 0) {
                System.out.println("Exiting system.");
                return;
            }
            
            // Get the selected cruise ship
            Cruise selectedCruiseShip = selectCruise(cruises, input);

            // Switch case that calls different methods depending on the user selection
            switch (menuChoice) {
                case 1:
                    displayCruiseInfo(selectedCruiseShip);
                    break;
                case 2:
                    displayExcursionInfo(selectedCruiseShip, input);
                    break;
                case 3:
                    displayPassengerInfo(selectedCruiseShip, input);
                    break;
                case 4:
                    bookExcursion(selectedCruiseShip, input);
                    break;
                case 5:
                    changePassengerCabin(selectedCruiseShip, input);
                    break;
                case 0:
                    System.out.println("Exiting the menu");
                    return;
                default:
                    System.out.println("Invalid option");
            }

            System.out.println("\nPress ENTER to return to the main menu...");
            input.nextLine();
        }
    }

    // This function displays the cruise inormation
    public static void displayCruiseInfo(Cruise cruise) {
        // Display the cruise information by ship name
        System.out.println("\n-----------------------------------------");
        System.out.println("|           Cruise information            |");
        System.out.println("-----------------------------------------");

        System.out.println("Ship name: " + cruise.getShip().getName()); // Ship name
        System.out.println("Passengers registered: " + cruise.getPassengerCount()); // Number of passengers
        System.out.println();
        // List the excursions available 
        System.out.println("Excursions: ");
        for (int i = 0; i < cruise.getExcursions().size(); i++) {
            System.out.println("Excursion " + (i + 1) + ": ");
            System.out.println(cruise.getExcursions().get(i).displayInfo());
            System.out.println("-------------------------------");
        }

        return;
    }

    // This function displays excursion information
    public static void displayExcursionInfo(Cruise cruise, Scanner input) {
        System.out.println("\n-------------------------------------------");
        System.out.println("|           Available Excursions           |");
        System.out.println("-------------------------------------------");

        // List all the excursion by port name
        for (int i = 0; i < cruise.getExcursions().size(); i++) {
            System.out.printf("%s...............................%d\n", cruise.getExcursions().get(i).getPort().getName(), i + 1);
        }

        // The excursion chosen and its index
        int choice = getSafeInt(input, 1, cruise.getExcursions().size(), false);
        Excursion excursionChoice = cruise.getExcursion(choice - 1);

        // Display the excursion information
        System.out.println("\n--------------------------------------------");
        System.out.println("|           Excursion information           |");
        System.out.println("--------------------------------------------");

        System.out.println("Day of excursion: " + excursionChoice.getDay());
        System.out.println("Passengers booked: ");

        ArrayList<Passenger> passengers = excursionChoice.getPassengers();

        // Arrange the names in alphabetical order in the excursions variable
        for (int i = 0; i < passengers.size() - 1; i++) {
            for (int j = 0; j < passengers.size() - i - 1; j++) {

                // Compare names using String compareTo()
                String name1 = passengers.get(j).getName();
                String name2 = passengers.get(j + 1).getName();

                if (name1.compareToIgnoreCase(name2) > 0) {
                    // Swap
                    Passenger temp = passengers.get(j);
                    passengers.set(j, passengers.get(j + 1));
                    passengers.set(j + 1, temp);
                }
            }
        }

        // Loop through the excursions sorted list displaying the name of each passenger
        for (int i = 0; i < passengers.size(); i++) {
            System.out.println(i + 1 + ". " + passengers.get(i).getName());
        }

        return;
    }

    // This function displays passenger information
    public static void displayPassengerInfo(Cruise cruise, Scanner input) {
        System.out.println("\n-------------------------------------------");
        System.out.println("|               Passengers                 |");
        System.out.println("-------------------------------------------");

        // Get the ArrayList of passengers and assign it here
        ArrayList<Passenger> passengers = sortPassengers(cruise);

        // Loop through the list and display them
        for (int i = 0; i < passengers.size(); i++) {
            System.out.printf("%d. %s\n", (i + 1), passengers.get(i).getName());
        }

        // The passenger chosen and the index
        int choice = getSafeInt(input, 1, passengers.size(), false);
        Passenger passengerChoice = passengers.get(choice - 1);;

        System.out.println("\n--------------------------------------------");
        System.out.println("|           Passenger information           |");
        System.out.println("--------------------------------------------");

        // Display the information of the passenger using the displayInfo method in it's class
        System.out.println(passengerChoice.displayInfo());

        return;
    }

    public static void bookExcursion(Cruise cruise, Scanner input) {
        System.out.println("\n-----------------------------------------");
        System.out.println("|               Passengers                |");
        System.out.println("-------------------------------------------");

        // Sorted passengers list using the sortPassengers method
        ArrayList<Passenger> passengers = sortPassengers(cruise);

        // Display the passengers in the list
        for (int i = 0; i < passengers.size(); i++) {
            System.out.printf("%d. %s\n", (i + 1), passengers.get(i).getName());
        }

        int choice = getSafeInt(input, 1, passengers.size(), false);
        Passenger passenger = passengers.get(choice - 1); // The variable will hold the passenger selected

        ArrayList<Excursion> availableExcursions = new ArrayList<>(); // Will hold availble excursions for the passenger

        // Loop through all the excursions in the cruise selected
        for (Excursion ex : cruise.getExcursions()) {
            // Get the excursions that the passenger is not in and have available spaces only
            if (!passenger.getExcursions().contains(ex) && ex.spacesLeft() > 0) {
                availableExcursions.add(ex); // Add them to availableExcursions list
            }
        }

        // Display the excursion information
        System.out.println("\n-----------------------------------------");
        System.out.println("|            Excursion Available            |");
        System.out.println("-------------------------------------------");

        // Display the excursions from the availableExcursions list
        for (int i = 0; i < availableExcursions.size(); i++) {
            System.out.println("Excursion " + (i + 1) + ":");
            System.out.println(availableExcursions.get(i).displayInfo());
            System.out.println("-------------------------------");
        }

        // Check is availableExcursions is empty and display a message
        if (availableExcursions.isEmpty()) {
            System.out.println("No excursions available to book");
            return;
        }

        int eChoice = getSafeInt(input, 1, availableExcursions.size(), true);

        // If the choice is wrong, display the message and return to the main menu
        if (eChoice == 0) {
            System.out.println("Returning to the main menu....");
            return;
        }

        Excursion excursionChoice = availableExcursions.get(eChoice - 1); // Will hold the chosen excursion

        excursionChoice.addPassenger(passenger); // Add the passenger to the chosen excursion to book the passenger
        passenger.addExcursion(excursionChoice); // Add the excursion chosen to the list of excursions the passenger is included in

        // Display the confirmation message
        System.out.println("\n------------------------------------------");
        System.out.println("           Booking successful           ");
        System.out.println("-------------------------------------------");
        System.out.println(passenger.getName() + " is now booked on " + excursionChoice.getPort().getName() + " on "
                + excursionChoice.getDay());
        System.out.println("-------------------------------------------");

        return;
    }

    public static void changePassengerCabin(Cruise cruise, Scanner input) {
        System.out.println("\n-----------------------------------------");
        System.out.println("|               Vacant Cabins                |");
        System.out.println("-------------------------------------------");

        // Get the vacant cabins using the vacantCabins() in Ship class 
        ArrayList<Cabin> cabins = cruise.getShip().vacantCabins();

        // If cabins is empty(have assigned passengers), display the message and return to the main menu
        if (cabins.isEmpty()) {
            System.out.println("Unfortunately all cabins have assigned passengers");
            System.out.println("Going back to the main menu");
            System.out.println();
            return;
        } else {
            // Display the cabin number and type of each cabin that is vacant
            for (int i = 0; i < cabins.size(); i++) {
                System.out.println("Cabin " + (i + 1) + ":");
                System.out.printf(" Cabin number %d\n", cabins.get(i).getCabinNumber());
                System.out.printf(" Cabin type: %s\n", cabins.get(i).getCabinType());
                System.out.println("-------------------------------");
            }

            System.out.println();
        }

        int cabinChoice = getSafeInt(input, 1, cabins.size(), true);
        Cabin cabin = cabins.get(cabinChoice - 1); // Holds chosen cabin

        // Request for input before continuing with the program
        System.out.println("Press \'Enter\' to continue to change passenger cabin");
        input.nextLine();

        // Get sorted passengers in the cruise
        ArrayList<Passenger> passengers = sortPassengers(cruise);

        // Display the passengers in the list
        for (int i = 0; i < passengers.size(); i++) {
            System.out.printf("%d. %s\n", (i + 1), passengers.get(i).getName());
        }

        int passengerChoice = getSafeInt(input, 1, passengers.size(), false);
        Passenger passenger = passengers.get(passengerChoice - 1);

        System.out.println("\nMoving passenger and all other passengers....");

        // Get the old cabin the passenger was assigned to
        Cabin passengerCabin = passenger.getCabin();

        // Get all the passengers in that cabin
        ArrayList<Passenger> cabinPassengers = new ArrayList<>(passengerCabin.getPassengers());

        // Remove each passenger from that cabin
        for (Passenger pass : cabinPassengers) {
            passengerCabin.removePassenger(pass);
        }

        // Move all passengers to the new cabin and assign the cabin to the passengers too
        for (Passenger pass : cabinPassengers) {
            cabin.addPassenger(pass);
            pass.setCabin(cabin);
        }
        System.out.println("Passengers moved successfully to Cabin " + cabin.getCabinNumber()
                + " of type " + cabin.getCabinType());
        System.out.println("Returning to the main menu...");

        return; // Return to the main menu
    }

    // Method is used for sorting passengers in alphabetical order
    public static ArrayList<Passenger> sortPassengers(Cruise cruise) {
        ArrayList<Passenger> passengers = new ArrayList<>(cruise.getPassengers());

        // Sorting in passengers in alphabetical order
        for (int i = 0; i < passengers.size() - 1; i++) {
            for (int j = 0; j < passengers.size() - i - 1; j++) {
                String name1 = passengers.get(j).getName();
                String name2 = passengers.get(j + 1).getName();

                // If name1 is lexicographically grater than name2 swap their objects
                if (name1.compareToIgnoreCase(name2) > 0) {
                    Passenger temp = passengers.get(j);
                    passengers.set(j, passengers.get(j + 1));
                    passengers.set(j + 1, temp);
                }
            }
        }

        return passengers; // Return sorted passenger objects
    }

    // This method handles user inputs 
    public static int getSafeInt(Scanner input, int min, int max, boolean allowCancel) {
        int choice;
        while (true) {
            try {
                // Display cancel option if allowCancel is true
                System.out.print("Enter choice (" + min + " to " + max
                        + (allowCancel ? ", or 0 to cancel" : "") + "): ");
                choice = input.nextInt();
                input.nextLine();

                // If user enters 0 it exits
                if (allowCancel && choice == 0) {
                    return 0;
                }

                // If the value is out of bound
                if (choice < min || choice > max) {
                    System.out.println("Invalid option. Please choose between " + min + " and " + max + ".");
                } else {
                    return choice;
                }
            } // Catch input error if user enters anything other than a number
            catch (InputMismatchException ex) {
                System.out.println("Invalid input. Please enter a NUMBER.");
                input.nextLine();  // clear wrong input
            }
        }
    }

}
