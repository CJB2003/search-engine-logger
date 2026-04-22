package com.pluralsight;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class SearchEngineApp {

    static Scanner myScanner = new Scanner(System.in);

    static void main(String[] args) {

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter dateTime = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss ");
        String timeStamp = now.format(dateTime);

        logUserAction("Launch");

        while(true) {
            System.out.println("Enter a search term (X to exit): ");
            String userInput = myScanner.nextLine();

            if (userInput.equalsIgnoreCase("X")) {
                System.exit(0);
                break;
            }
            logUserAction("Search : " + userInput);
        }
    }
    //method for logging the users action
    public static void logUserAction(String action) {
        try {
            System.out.print("Give a file name: ");
            String fileName = myScanner.nextLine();

            //filewrite and buffered writer
            FileWriter fileWriter = new FileWriter("src/main/resources" + fileName);
            BufferedWriter buffWriter = new BufferedWriter(fileWriter);

            buffWriter.write(timeStamp + " " + action);
            buffWriter.newLine();

        } catch(Exception e) {
            System.out.println("Could not write to file.");
        }
    }
}
