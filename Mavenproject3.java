/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject3;

/**
 *
 * @author Student
 */
import  java.util.Scanner;


public class Mavenproject3 {
  public static void main(String[] args) {
       
      Scanner input = new Scanner(System.in);
        
        System.out.print("Enter current airtime balance: ");
        double currentAirtimeBalance = input.nextDouble();
        
        System.out.print("Enter the data price: ");
        double dataPrice = input.nextDouble();
        
        if (currentAirtimeBalance <=0) {
            System.out.println("Invalid balance");
        }
        else {
            double remainingCurrentAirtimeBalance = currentAirtimeBalance - dataPrice;
            
            if (currentAirtimeBalance <0) {
                System.out.println("Insufficient funds");
                
        }
            else if (remainingCurrentAirtimeBalance >50) {
                System.out.println("You qualify for bonus offer! ");
                
        }
        
            System.out.println("Current Airtime Balance : " + currentAirtimeBalance);
            System.out.println("Data Price : " + dataPrice);
            System.out.println("Remaining Current Airtime Balance : " +remainingCurrentAirtimeBalance);
        }
    }
}
