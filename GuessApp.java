/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.guessapp;

/**
 *
 * @author RC_Student_Lab
 */
import java.util.Scanner;

public class GuessApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int secretNumber = 7; // fixed secret number
        int guess = 0;

        System.out.println("Guess a number between 1 and 10!");

        while (guess != secretNumber) {
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();

            if (guess == secretNumber) {
                System.out.println("Congratulations! You guessed it!");
            } else {
                System.out.println("Try again!");
            }
        }
    }
}
