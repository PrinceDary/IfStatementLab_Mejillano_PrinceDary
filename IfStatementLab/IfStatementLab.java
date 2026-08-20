/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ifstatementlab;

import java.util.Scanner;

/**
 *
 * @author Prince Dary
 */
public class IfStatementLab {

        public static void main(String[] args) {
        String SPACE;
        SPACE = " ";
        String RESULT = "---RESULT---";

        System.out.println("Good Day Sir Jamie! To grade my work, please select one of the following:");
        System.out.println("1. Age Category Checker");
        System.out.println("2. Temperature Evaluator");
        System.out.println("3. Grade Evaluator");
        System.out.println("4. Circle Calculator");
        System.out.println("5. Even or Odd Interger Identifier");
        Scanner TEST = new Scanner(System.in);
        int SWITCH = TEST.nextInt();
        switch (SWITCH) {
        
            case 1:
        Scanner Age = new Scanner(System.in);
        System.out.println("To procced, please enter your age: ");
        int AGE = Age.nextInt();
        
        if (AGE < 13){
            System.out.println(RESULT);
            System.out.println("You are a child");
        } else if (AGE > 19) {
            System.out.println(RESULT);
            System.out.println("You are an adult");
        } else {
            System.out.println(RESULT);
            System.out.println("You are a teenager");
        }
        
        System.out.println(SPACE);
        System.out.println(SPACE);
        
        break;
        
        
            case 2:
        Scanner Weather = new Scanner(System.in);
        
        System.out.println("What is today's temperature in Digos City, Davao del Sur, Philippines?");
        Double WEATHER = Weather.nextDouble();
        
        if (WEATHER < 0) {
            System.out.println(RESULT);
            System.out.println("Freezing Point");
        } else if (WEATHER < 25) {
            System.out.println(RESULT);
            System.out.println("Normal Weather");
        } else {
            System.out.println(RESULT);
            System.out.println("Hot Weather");
        }
        
        System.out.println(SPACE);
        System.out.println(SPACE);
        
        break;

        
            case 3:
        Scanner Grade = new Scanner(System.in);
        
        System.out.println("The test you took on August 17, 2026 needs to be classified. Please enter your test score out of 100.");
        int GRADE = Grade.nextInt();
        
        if (GRADE > 100) {
            System.out.println(RESULT);
            System.out.println("Invalid score. The test is only 100 points.");
        } else if (GRADE >= 90) {
            System.out.println(RESULT);
            System.out.println("Excellent");
        } else if (GRADE <= 89 && GRADE >= 75) {
            System.out.println(RESULT);
            System.out.println("Good");
        } else {
            System.out.println(RESULT);
            System.out.println("Needs Improvement");
        }
        
        System.out.println(SPACE);
        System.out.println(SPACE);
        
        break;
        
        
            case 4:
        Scanner Circle = new Scanner(System.in);
        
        System.out.println("What is the radius of the circle?");
        Double RADIUS = Circle.nextDouble();
        
        double area = Math.PI * Math.pow(RADIUS, 2);
        double circumference = 2 * Math.PI * RADIUS;
        
        if (RADIUS <= 0) {
            System.out.println(RESULT);
            System.out.println("Invalid Radius.");
        } else {
            System.out.println(RESULT);
            System.out.println("The Area of the Circle if it's radius is " + RADIUS + " is equal to " + area);
            System.out.println("The Circumference of the Circle if it's raidus is " + RADIUS + " is equal to " + circumference);
        }
        
        System.out.println(SPACE);
        System.out.println(SPACE);
        
        break;
        
        
            case 5:
        Scanner Identifier = new Scanner(System.in);
        
        System.out.println("To determine if the integer is even or odd, please enter a number.");
        int Number = Identifier.nextInt();
        
        if (Number % 2 == 0) {
        System.out.println(RESULT);
        System.out.println(Number + " is an even number");
        } else {
        System.out.println(RESULT);
        System.out.println(Number + " is an odd number");
        }
        break;
    }    
        
        
        
        
        
        
    }
}
    

