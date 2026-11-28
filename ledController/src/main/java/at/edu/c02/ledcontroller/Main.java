package at.edu.c02.ledcontroller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    /**
     * This is the main program entry point. TODO: add new commands when implementing additional features.
     */
    public static void main(String[] args) throws IOException, Exception {
        LedController ledController = new LedControllerImpl(new ApiServiceImpl());

        String input = "";
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        while(!input.equalsIgnoreCase("exit"))
        {
            System.out.println("=== LED Controller ===");
            System.out.println("Enter 'demo' to send a demo request");
            System.out.println("Enter 'exit' to exit the program");
            input = reader.readLine();
            if(input.equalsIgnoreCase("demo"))
            {
                ledController.demo();
            }

            if (input.startsWith("run")) {

                String[] parts = input.split(" ");
                if (parts.length == 3) {
                    String color = parts[1];
                    int rotations = Integer.parseInt(parts[2]);
                    ledController.runLight(color, rotations);
                } else {
                    System.out.println("Falsches Format! Benutze: run <farbe> <umdrehungen> (z.B. run red 2)");
                }
            }
        }
    }
}
