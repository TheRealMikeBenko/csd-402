import java.io.*;
import java.util.*;

/*
 * Michael Benko
 * 2026-12-5
 * CSD402-302E Java for Programmers (2273-DD)
 * Module 9.2 Programming Assignment – Exception Handling & Text I/O
 *
 * Description:
 * This program creates a file named data.file if it does
 * not already exist. The program generates 10 random
 * integers and writes them to the file, or appends the
 * integers to an existing file. After writing the data,
 * the file is closed, reopened, and the contents are read
 * and displayed to the user. Additional validation and
 * exception handling are included to improve program
 * reliability.
 */

public class Program2FileIO {
    
    public static void main(String[] args) {
        PrintWriter writeData = null;
        Scanner readData = null;
        File dataFile = new File("data.file");
        
        // Create file if necessary
        try {
            if (dataFile.createNewFile()) {
                System.out.println("File created: " + dataFile.getAbsolutePath());
            }
            else {
                System.out.println("File " + dataFile.getAbsolutePath() + " already exists.");
            }
        }
        catch (IOException e) {
            System.out.println("Error creating file: " + e.getMessage());
        }
        
        // Write or append 10 random integers to the file
        try {
            writeData = new PrintWriter(new FileOutputStream(dataFile, true));
            System.out.println("\nWriting random numbers to file...");
            for (int i = 0; i < 10; i++) {                
                writeData.print((int)(Math.random() * 100) + " ");
            }            
        }
        catch(IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
        finally {
            if (writeData != null) {
                writeData.close();
            }
        }
        
        // Read file contents
        try {
            System.out.println("\nReading file contents...");
            readData = new Scanner(dataFile);
            while(readData.hasNext()) {
                System.out.print(readData.next()+ " ");
            }
            System.out.println();
        }
        catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        finally {
            if (readData != null) {
                readData.close();
            }
        }
    }
    
}
