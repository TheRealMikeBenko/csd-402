
/*
 * Michael Benko
 * 2026-12-13
 * CSD402-302E Java for Programmers (2273-DD)
 * Module 10.2 Programming Assignment – Abstract Classes and Interfaces
 *
 * Description:
 * This abstract superclass stores information common to
 * all divisions, including the division name and account
 * number. The class provides a constructor for
 * initializing these values and defines the abstract
 * display() method that must be implemented by all
 * subclasses.
 */

public abstract class Division {
    
    private String divisionName;
    private int accountNumber;
    
    public Division(String divisionName, int accountNumber) {
        
        // Validate division name
        if (divisionName == null || divisionName.trim().isEmpty()) {
            throw new IllegalArgumentException("Division name cannot be blank.");
        }
        this.divisionName = divisionName;
        
        // Validate account number
        if (accountNumber <= 0) {
            throw new IllegalArgumentException("Account number must be a positive integer.");
        }        
        this.accountNumber = accountNumber;
    }
    
    public String getDivisionName() {
        return divisionName;
    }
    
    public int getAccountNumber() {
        return accountNumber;
    }
    
    public abstract void display();
}
