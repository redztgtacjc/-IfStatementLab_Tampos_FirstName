/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ifstatementlab1;

import java.util.Scanner;

/**
 *
 * @author Nitro V
 */
public class IfstatementLab1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("Problem 1");
        Scanner input = new Scanner(System.in);
        System.out.println("What is your age?");
        int age = input.nextInt();

        if (age < 13) {
            System.out.println("You are a child");
        } else if (age < 19) {
            System.out.println("You are a teen");
        } else {
            System.out.println("You are an adult");
        }

        System.out.println("Problem 2");
        System.out.println("What is today's wheather");
        int wheather = input.nextInt();

        if (wheather < 0) {
            System.out.println("Freezing point");
        } else if (wheather <= 25) {
            System.out.println("Normal wheather");
        } else {
            System.out.println("Hot wheather");
        }

        System.out.println("Problem 3");
        System.out.println("What's your score");
        int Score = input.nextInt();

        if (Score < 90) {
            System.out.println("Needs improvement");
        } else if (Score < 89) {
            System.out.println("Goods");
        } else {
            System.out.println("Excellent");
        }

        System.out.println("Problem 4");
        System.out.println("Input any radius of a circle");
        double rad = input.nextDouble();

        double area = (Math.PI * Math.pow(rad, 2));
        double circumference = (2 * Math.PI * rad);

        System.out.println("The area = " + area);
        System.out.println("The circumference =" + circumference);

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter an integer");
        int number = scanner.nextInt();

        if (number % 2 == 0) {
            System.out.println(number + " is even");
        } else {
            System.out.println(number + " is odd");
        }
    }

}
