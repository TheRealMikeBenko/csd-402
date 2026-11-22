package module_7_2;

import java.util.ArrayList;

/*
 * Michael Benko
 * 2026-11-22
 * CSD402-302E Java for Programmers (2273-DD)
 * Module 7.2 Programming Assignment – Oriented Classes and Thinking
 *
 * Description:
 * This program demonstrates object-oriented thinking by
 * reusing the Fan class from the previous assignment.
 * The program creates a collection of Fan objects and
 * uses methods to display both individual Fan instances
 * and collections of Fan instances without using the
 * toString() method.
 */

public class UseFans {
    
    // Display information for a single Fan instance
    public static void displayFan(Fan fan) {
        if(fan == null) {
            System.out.println("Fan cannot be null.");
        }
        else {
            System.out.println("Speed: "+ fan.getSpeed() + "\nPower on: " 
                + fan.isOn() + "\nRadius: " + fan.getRadius() + "\nColor: " 
                + fan.getColor() + "\n");
        }
    }
    
    // Display information for all Fan instances in a collection
    public static void displayFans(ArrayList<Fan> fans) {
        if(fans == null) {
            System.out.println("Fan collection cannot be null.");
        }
        else if (fans.isEmpty()) {
            System.out.println("No fans to display.");
        }
        else {
            for (Fan f : fans) { //Enhanced for loop used based on Module 4.2 feedback, "consider enhanced for loops (common with array iteration) for improved code quality"
            System.out.println("Fan# " + (fans.indexOf(f)+1)); // Using index to number the fans in the output.
            displayFan(f);
            }
        }   
    }
    
    public static void main(String[] args) {
        // Declare and initialize a collection for 'Fan' instances
        ArrayList<Fan> fans = new ArrayList<>();
        
        // Add Fan objects to the collection
        fans.add(new Fan());
        fans.add(new Fan(Fan.FAST, true, 10, "blue"));
        fans.add(new Fan(Fan.MEDIUM, true, 8, "red"));
        
        System.out.println("Printing a single instance of Fan 1 using the displayFan method.");
        System.out.println("Fan# 1");
        displayFan(fans.get(0));
        
        System.out.println("Printing each Fan instance in the ArrayList using the displayFans method.");
        displayFans(fans);
    }
}

class Fan {
    // Constants
    public static final int STOPPED = 0;
    public static final int SLOW = 1;
    public static final int MEDIUM = 2;
    public static final int FAST = 3;

    // Fields
    private int speed = STOPPED;
    private boolean on = false;
    private double radius = 6;
    private String color = "white";

    // Constructors
    public Fan() {
        
    }
    
    public Fan(int speed, boolean on, double radius, String color) {
        this.setSpeed(speed);
        this.setOn(on);
        this.setRadius(radius);
        this.setColor(color);
    }

    // Speed Methods
    public int getSpeed() {
        return this.speed;
    }
    
    public void setSpeed(int speed) {
        if(speed >= STOPPED && speed <= FAST) {
            this.speed = speed;
        }
        else {
            System.out.println("Speed must be STOPPED (0), SLOW (1), MEDIUM (2), or FAST (3).");
        }
    }
    
    // Power Methods
    public boolean isOn() {
        return this.on;
    }
    
    public void setOn(boolean on) {
        this.on = on;
    }
    
    // Radius Methods
    public double getRadius() {
        return this.radius;
    }
    
    public void setRadius(double radius) {
        if(radius>0) {
            this.radius = radius;
        }
        else {
            System.out.println("Radius must be greater than zero.");
        }
    }
    
    // Color Methods
    public String getColor() {
        return this.color;
    }
    
    public void setColor(String color) {
        if(color == null) {
            System.out.println("Color cannot be null.");
        }
        else {
            color = color.trim();
            if(color.isEmpty()) {
                System.out.println("Color cannot be empty.");
            }
            else {
                this.color = color;
            }
        }
    }
}