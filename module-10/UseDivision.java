
/*
 * Michael Benko
 * 2026-12-13
 * CSD402-302E Java for Programmers (2273-DD)
 * Module 10.2 Programming Assignment – Abstract Classes and Interfaces
 *
 * Description:
 * This application demonstrates the use of an abstract
 * superclass and inheritance. The program creates two
 * DomesticDivision objects and two InternationalDivision
 * objects using constructors that require all necessary
 * field values. Each object implements the abstract
 * display() method defined in the Division superclass
 * and displays information specific to its division type.
 */

public class UseDivision {

    public static void main(String[] args) {
        DomesticDivision div1 = new DomesticDivision("Southern Division", 1001, "Florida");
        DomesticDivision div2 = new DomesticDivision("Central Division", 2001, "Missouri");
        InternationalDivision div3 = new InternationalDivision("Asian Division", 3001, "Philippines", "Tagalog");
        InternationalDivision div4 = new InternationalDivision("European Division", 4001, "Austria", "German");
        
        div1.display();
        div2.display();
        div3.display();
        div4.display();

    }
    
}
