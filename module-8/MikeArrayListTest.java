import java.util.ArrayList;
import java.util.Scanner;

/*
 * Michael Benko
 * 2026-11-27
 * CSD402-302E Java for Programmers (2273-DD)
 * Module 8.2 Programming Assignment – Inheritance and Polymorphism
 *
 * Description:
 * This program prompts the user to enter integer values and
 * stores them in an ArrayList until the user enters 0.
 * The ArrayList is then passed to the max() method, which
 * finds and returns the largest value contained in the list.
 * If the ArrayList is empty, the method returns 0.
 * Additional testing and validation are included to ensure
 * the program handles invalid or unexpected input safely.
 */

public class MikeArrayListTest {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList <Integer> list = new ArrayList<>();
        
        // Test the max() method using known values
        ArrayList<Integer> testList = new ArrayList<>();
        testList.add(5);
        testList.add(10);
        testList.add(3);
        testList.add(0);

        System.out.println("Test list max value: " + max(testList)+"\n");

        System.out.print("Enter an integer (0 to stop): ");
             
        // Continue accepting integers until 0 is entered
        while (true) {
            while (!input.hasNextInt()) {
                System.out.print("Invalid input. Enter an integer (0 to stop): ");
                input.next();
            }
            int userInt = input.nextInt();
            list.add(userInt);
            if (userInt == 0) {
                break;
            }
            System.out.print("Enter an integer (0 to stop): ");
        }
        input.close();
        Integer largest = max(list);
        System.out.println("Largest value: " + largest);
    }
    
    // Returns the largest Integer contained in the ArrayList.
    // Returns 0 if the list is null, empty, or contains no Integers.
    public static Integer max(ArrayList list) {
        if (list == null) {
            System.out.println("List cannot be null.");
            return 0;
        }

        if (list.isEmpty()) {
            System.out.println("List is empty. Returning 0.");
            return 0;
        }
        
        Integer maxVal = null;
        for (int i = 0; i < list.size(); i++) {
            // Process only Integer values found in the list
            if (list.get(i) instanceof Integer) {
                Integer current = (Integer) list.get(i);
                if (maxVal == null) {
                    maxVal = current;
                }
                if (current > maxVal) {
                    maxVal = current;
                }
            }
        }
        if (maxVal == null) {
            System.out.println("The list contained no integers.");
            return 0;
        }
        return maxVal;
    }
    
}
