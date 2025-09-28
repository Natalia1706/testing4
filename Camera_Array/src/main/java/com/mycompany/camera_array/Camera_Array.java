/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.camera_array;

import java.util.Scanner;

/**
 *
 * @author kiara
 */
public class Camera_Array {

    public static void main(String[] args) {
        //Import Scanner 
        Scanner kb = new Scanner(System.in);
        
        // Create 2D array to hold the values in the table
        int[][] cameraCost = {{10500,8500},
                              {9500,7200},
                              {12000,8000}};
        
        // Create 1D arrays for the Types of Camera and Manufacrters
        String[] Types = {"MIRRORLESS" , "DSLR"};
        String[] Manufacturer = {"CANNON" , "SONY" , "NIKON"};
        
        // Display
        System.out.println("-".repeat(50) + "\nCAMERA TECHNOLOGY REPORT\n" + "-".repeat(50));
        System.out.println("\t" + Types[0] + "\t" + Types[1]);
        // Implement for loop
        
        // Outter Loop --> Rows
        for (int i = 0; i < cameraCost.length; i++) {
            System.out.print(Manufacturer[i] + "\t");
            
            // Inner Loop --> Columns
            for (int j = 0; j < cameraCost[i].length; j++) {
                System.out.print(cameraCost[i][j] + "\t\t");
            }
            // Leave a Line
            System.out.println();
        }
       
          // Display
        System.out.println("-".repeat(50) + "\nCAMERA TECHNOLOGY RESULTS\n" + "-".repeat(50));
        
        // Track largest difference
        int maxDiff = 0;
        String maxDiffManufacturer = "";
        
        // Go through the 1d array
        for (int i = 0; i < Manufacturer.length; i++) {
            
            // Calculate difference between Mirrorless and DSLR for each manufacturer
            int diff = Math.abs(cameraCost[i][0] - cameraCost[i][1]);
            
            // Update maximum tracker
            if (diff > maxDiff) {
                maxDiff = diff;
                maxDiffManufacturer = Manufacturer[i];
            }
            
            // Check if total is greater than 2500 then display with ***
            if (diff >= 2500) {
                System.out.println(Manufacturer[i] + "\t" + diff + "***");
            } else {
                System.out.println(Manufacturer[i] + "\t" + diff);
            }
        }
        
        // Display manufacturer with most cost difference
        System.out.println("\nCAMERA WITH THE MOST COST DIFFERENCE: " + maxDiffManufacturer);
        System.out.println("-".repeat(50));
    }
}