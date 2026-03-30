/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.firstproject;

/**
 *
 * @author khuma
 */
import java.util.Scanner;

public class Firstproject {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int airtimeBalance;
        int priceBundle;
        int remainingBalance;
        
        System.out.print("Enter your current airtime balance:");
        airtimeBalance = input.nextInt();
        
        System.out.print("Enter price bundle you want buy:");
        priceBundle = input.nextInt();
        
        if (airtimeBalance <= 0)
            System.out.println("Invalid balance");
        
        else if (airtimeBalance >= priceBundle){
            remainingBalance = airtimeBalance - priceBundle;
            
            System.out.println("Purchase successful");
            System.out.println("Remaining balance: + remainingBalance");
        
            if (remainingBalance > 50){
                System.out.println("You qualify for a bonus offer");
            }
        }   
        else {
            System.out.println("Insufficient funds");
        }   
        
        input.close();
    }
}
