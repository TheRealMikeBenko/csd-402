
/*
 * Michael Benko
 * 2026-12-13
 * CSD402-302E Java for Programmers (2273-DD)
 * Module 10.2 Programming Assignment – Abstract Classes and Interfaces
 *
 * Description:
 * This class extends Division and represents a domestic
 * division. In addition to the division name and account
 * number, it stores the state in which the division is
 * located. The class provides an implementation of the
 * display() method.
 */

public class DomesticDivision extends Division {
    
    private String state;
    
    public DomesticDivision(String divisionName, int accountNumber, String state) {
        
        super(divisionName, accountNumber);
        
        // Validate state value
        if (state == null || state.trim().isEmpty()) {
            throw new IllegalArgumentException("State cannot be blank.");
        }        
        this.state = state;
        
    }
    
    public String getState() {
        return state;
    }
    
    @Override
    public void display() {
        
        System.out.println("Division Type: Domestic");
        System.out.println("Division Name: " + super.getDivisionName());
        System.out.println("Account Number: " + super.getAccountNumber());
        System.out.println("State: " + getState());
        System.out.println();
        
    }
    
}
