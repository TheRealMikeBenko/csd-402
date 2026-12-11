
/*
 * Michael Benko
 * 2026-12-13
 * CSD402-302E Java for Programmers (2273-DD)
 * Module 10.2 Programming Assignment – Abstract Classes and Interfaces
 *
 * Description:
 * This class extends Division and represents an
 * international division. In addition to the division
 * name and account number, it stores the country and
 * language associated with the division. The class
 * provides an implementation of the display() method.
 */

public class InternationalDivision extends Division {
    
    private String country;
    private String language;
    
    public InternationalDivision(String divisionName, int accountNumber, String country, String language) {
        
        super(divisionName, accountNumber);
        
        // Validate country value
        if (country == null || country.trim().isEmpty()) {
            throw new IllegalArgumentException("Country cannot be blank.");
        }
        
        // Validate language value
        if (language == null || language.trim().isEmpty()) {
            throw new IllegalArgumentException("Language cannot be blank.");
        }        

        this.country = country;
        this.language = language;
        
    }
    
    public String getCountry() {
        return country;
    }
    
    public String getLanguage() {
        return language;
    }
    
    @Override
    public void display() {
        
        System.out.println("Division Type: International");
        System.out.println("Division Name: " + super.getDivisionName());
        System.out.println("Account Number: " + super.getAccountNumber());
        System.out.println("Country: " + getCountry());
        System.out.println("Language: " + getLanguage());
        System.out.println();
        
    }
    
}
