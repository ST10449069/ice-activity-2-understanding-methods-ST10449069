package com.mycompany.ice_activity2_st10449069;


public class StudentUtility {
    public double CalculateAverage(double n1, double n2, double n3, double n4) {
        return (n1 + n2 + n3 + n4) / 4;
    }
    public int ConvertMinutesToSeconds(int minutes){
        return minutes * 60;
    }
    public String GetFullName(String firstName, String surname){
        return firstName + " " + surname;
    }
    public boolean isMultipleOfFive(int number){
        return number % 5 == 0;
    }
}
