/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.car_one_and_two_array;

import java.util.Scanner;

/**
 *
 * @author kiara
 */
public class Car_One_And_Two_Array {

    public static void main(String[] args) {
        // Import Scanner
            Scanner kb = new Scanner(System.in);
            
            // Prompt User
            System.out.print("Enter the number of Car accidents for Cape Town: "); 
            int capeCar = kb.nextInt();
            
            System.out.print("Enter the number of Motor Bike accidents for Cape Town: "); 
             int capeBike = kb.nextInt();
            
            System.out.print("Enter the number of Car accidents for Johannesburg: "); 
             int joCar = kb.nextInt();
            
            System.out.print("Enter the number of Motor Bike accidents for Johannesburg: "); 
             int joBike = kb.nextInt();
            
            System.out.print("Enter the number of Car accidents for Port Elizabeth: "); 
             int PECar = kb.nextInt();
            
            System.out.print("Enter the number of Motor Bike accidents for Port Elizabeth: "); 
              int PEBike = kb.nextInt();
           
          // Create 1D arrat
          String City[] = {"Cape Town" , "Johannesburg" , "Port Elizabeth"};
         
          // Create 2D Arry
         int[][] roadAccidents = {{capeCar , capeBike },
                                  {joCar , joBike },
                                  {PECar , PEBike }};
   
         // Display
         System.out.println("-".repeat(50) + "\nROAD ACCIDENT REPORT\n" + "-".repeat(50));
         System.out.println("\t\tCar\t\tMotor Bike");
         
         // GO THROUGH ARRAY
              // Inner Loop --> Rows
        for (int i = 0; i < City.length; i++) {
            System.out.print(City[i] + "\t"); 
            
            // Ouuter Loop --> 
            for (int j = 0; j < roadAccidents[i].length; j++) {
                System.out.print(roadAccidents[i][j] + "\t\t");
            }
            // Leave a Line
            System.out.println();
            }
         
        // Display total for each city
        System.out.println("-".repeat(50) + "\nROAD ACCIDENT TOTAL FOR EACH CITY\n" + "-".repeat(50));  
        
        // finding total for city store it in an array
        int[] total = new int[City.length];
        //go through the city array
        for (int i = 0; i < City.length; i++) {
            // calc the total
            total[i] = roadAccidents[i][0] + roadAccidents[i][1];
            System.out.println(City[i] + "\t" + total[i]);
        }
        
        // Find the city with the most accidents
        int maxTotal = total[0];
        String maxCity = City[0];
        
        // go through the array and check if total is greater than max total
        for (int i = 1; i < City.length; i++) {
            if (total[i] > maxTotal) {
                maxTotal = total[i];
                maxCity = City[i];
            }
        }
        
        // Display result
        System.out.println("\nCITY WITH THE MOST VEHICLE ACCIDENTS: " + maxCity );
        System.out.println("-".repeat(50));
    }
}