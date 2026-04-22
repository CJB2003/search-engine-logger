package com.pluralsight;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class SearchEngineApp {

    static Scanner myScanner = new Scanner(System.in);

    static void main(String[] args) {
        //prompts user for the file name
        System.out.print("Enter a file name: ");
        String fileName = myScanner.nextLine();

        logUserAction("Launch", fileName);

        //while loop that prompts user for input and exits if they type X
        while(true) {
            System.out.print("Enter a search term (X to exit): ");
            String userInput = myScanner.nextLine();

            if (userInput.equalsIgnoreCase("X")) {
                System.exit(0);
                break;
            }
            logUserAction("Search : " + userInput, fileName);
        }
    }
    //method for logging the users action
    public static void logUserAction(String userAction, String fileName) {
        //local date time and the formatter for it
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter dateTime = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss ");
        String timeStamp = now.format(dateTime);

        try {
            //filewrite and buffered writer
            FileWriter fileWriter = new FileWriter("src/main/resources/" + fileName, true);
            BufferedWriter buffWriter = new BufferedWriter(fileWriter);

            //writes the time stampe and the users action to the text file
            buffWriter.write(timeStamp + " " + userAction);
            buffWriter.newLine();

            //closes the writer
            buffWriter.close();

            //catch case for errors
        } catch(Exception e) {
            System.out.println("Could not write to file.");
        }
    }
}
