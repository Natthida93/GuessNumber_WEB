package org.example;
import java.util.Scanner;
import java.util.Random;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class Main {
    public static void main(String[] args) {
        Random RN = new Random();
        int systemNO = RN.nextInt(100) + 1;


        //limit attempt
        int limit_attempt = 7 ;

        Scanner input = new Scanner(System.in);


        boolean won = false;
        for(int attempt = 1; attempt <= limit_attempt; attempt++) {
            System.out.print("Attempt " + attempt + " of " + limit_attempt + ": Guess the number (1-100): ");
            int guess = input.nextInt();
            if (guess == systemNO) {
                won = true;
                break;
            } else if (guess < systemNO) {
                System.out.println("too low");
            } else {
                System.out.println("too high");
            }

            if (Math.abs(systemNO - guess) <= 5) {
                System.out.println("you're very close!");
            }
        }
            if(won){
                System.out.println("Congrats you guessed it right! The number was " + systemNO);
            }else{
                System.out.println("Out of attempts! The number was" + systemNO);
            }

        input.close();
        }

    }
