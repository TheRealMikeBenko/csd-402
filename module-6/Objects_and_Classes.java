package objects_and_classes;

/*
 * Michael Benko
 * 2026-11-13
 * CSD402-302E Java for Programmers (2273-DD)
 * Module 6.2 Programming Assignment – Objects and Classes
 *
 * Description:
 * This program demonstrates object-oriented programming by
 * creating a Fan class containing constants, private fields,
 * constructors, accessor and mutator methods, and a toString()
 * method. The program creates Fan objects using both default
 * and argument constructors and displays the state of each fan.
 */
public class Objects_and_Classes {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Create and test Fan objects
        Fan fan1 = new Fan();
        Fan fan2 = new Fan(Fan.FAST, true, 10, "blue");
        
        System.out.println("Fan 1:"+fan1);
        System.out.println("\nFan 2:"+fan2);
        
        // Demonstrating that getters and setters work        
        System.out.println("\nUpdating Fan 1 using setter methods...");

        fan1.setSpeed(Fan.MEDIUM);
        fan1.setColor("red");
        fan1.setOn(true);
        fan1.setRadius(8);

        System.out.println("\nResults from getters:");
        System.out.println("Fan 1 speed: " + fan1.getSpeed());
        System.out.println("Fan 1 power: " + fan1.isOn());
        System.out.println("Fan 1 radius: " + fan1.getRadius());
        System.out.println("Fan 1 color: " + fan1.getColor());

        System.out.println("\nFan 1 after updates:"+fan1);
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
        this.speed = speed;
        this.on = on;
        this.radius = radius;
        this.color = color;
    }

    // Speed Methods
    public int getSpeed(){
        return speed;
    }
    
    public void setSpeed(int speed){
        this.speed = speed;
    }
    
    // Power Methods
    public boolean isOn(){
        return on;
    }
    
    public void setOn(boolean on){
        this.on = on;
    }
    
    // Radius Methods
    public double getRadius(){
        return radius;
    }
    
    public void setRadius(double radius){
        this.radius = radius;
    }
    
    // Color Methods
    public String getColor(){
        return color;
    }
    
    public void setColor(String color){
        this.color = color;
    }

    // Return a string representation of the Fan object's current state
    @Override
    public String toString(){
        return "\nSpeed: " + speed +
               "\nPower: " + on +
               "\nRadius: " + radius +
               "\nColor: " + color;
    }

}