/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.textsteganographysystem;


import java.io.*;
import java.util.Scanner;

public class TextSteganographySystem {

    // Method to encode message
    public static void encodeMessage(String coverText,
                                     String secretMessage,
                                     String outputFile)
            throws IOException {

        FileWriter writer = new FileWriter(outputFile);

        // Writing original cover text
        writer.write(coverText);

        // Separator
        writer.write("\n###SECRET###\n");

        // Writing secret message
        writer.write(secretMessage);

        writer.close();

        System.out.println("Message Hidden Successfully!");
    }

    // Method to decode message
    public static void decodeMessage(String encodedFile)
            throws IOException {

        BufferedReader reader =
                new BufferedReader(new FileReader(encodedFile));

        String line;

        boolean found = false;

        System.out.println("\nHidden Message:");

        while ((line = reader.readLine()) != null) {

            if (found) {

                System.out.println(line);
            }

            if (line.equals("###SECRET###")) {

                found = true;
            }
        }

        reader.close();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            // Accept cover text
            System.out.println("Enter Cover Text:");

            String coverText = sc.nextLine();

            // Accept secret message
            System.out.println("Enter Secret Message:");

            String secretMessage = sc.nextLine();

            // Output file
            String outputFile = "encoded_text.txt";

            // Encode
            encodeMessage(coverText,
                    secretMessage,
                    outputFile);

            // Decode
            decodeMessage(outputFile);

            System.out.println(
                    "\nEncoded file saved as: "
                    + outputFile);

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
