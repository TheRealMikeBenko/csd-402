import java.util.ArrayList;
import java.util.Scanner;

/*
 * Michael Benko
 * 2026-12-5
 * CSD402-302E Java for Programmers (2273-DD)
 * Module 9.2 Programming Assignment – Exception Handling & Text I/O
 *
 * Description:
 * This program creates an ArrayList containing at least
 * 10 String values and displays the contents using a
 * for-each loop. The user is prompted to select an
 * element to display again. The program uses exception
 * handling with a try-catch block to display the selected
 * element and handle invalid index values by displaying
 * an "Out of Bounds" message. Additional validation and
 * testing are included to improve program reliability.
 */

public class Program1ArrayListExceptions {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList <String> cars = new ArrayList<>();
        cars.add("Buick");
        cars.add("Pontiac");
        cars.add("GMC");
        cars.add("Chevrolet");
        cars.add("Cadillac");
        cars.add("Volkswagen");
        cars.add("Nissan");
        cars.add("Honda");
        cars.add("Lamborghini");
        cars.add("Ferrari");
        
        for (String car : cars) {
            System.out.println(cars.indexOf(car)+ " - " + (car));  // Displays the index number and the string.
        }
        System.out.print("\nSelect an index to display: ");
        // Demonstrates autoboxing and auto-unboxing
        String userInput = input.nextLine();        
        try {
            Integer indexChoice = Integer.parseInt(userInput); // Demonstrates autoboxing from int to Integer.
            System.out.println(cars.get(indexChoice));  // Uses auto-unboxing.
        }
        catch (NumberFormatException e) {
            System.out.println("Invalid input."); // Throws an exception if a non-integer is entered.
        }        
        catch (IndexOutOfBoundsException e) {
            System.out.println("Out of Bounds"); // Throws an exception if an integer outside of the index (0-9) is entered.
        }      
        input.close();
    }
    
}
