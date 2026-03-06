package com.mycompany.ice_activity2_st10449069;

import java.util.Scanner;

public class ICE_Activity2_ST10449069 {

    public static void main(String[] args) {
        StudentUtility utility = new StudentUtility();
        Scanner input = new Scanner(System.in);
        
        double avg = utility.CalculateAverage(12.5, 15.0, 22, 0);
        System.out.println("The average is: " + avg);
        
        int userMinutes = input.nextInt();
        int seconds = utility.ConvertMinutesToSeconds(userMinutes);
        System.out.println(userMinutes + "minutes is" + seconds + "seconds");
        
        String fullName = utility.GetFullName("Koketso", "Ratsoma");
        System.out.println("\n Full Name: " + fullName);
        
        System.out.println("\n Checking Multiples of Five: ");
        
        boolean check1 = utility.isMultipleOfFive(50);
        boolean check2 = utility.isMultipleOfFive(17);
        
        System.out.println("Is 50 a multiple of 5? " + check1);
        System.out.println("Is 50 a multiple of 5? " + check2);
    }
}
