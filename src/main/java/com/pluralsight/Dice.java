package com.pluralsight;

public class Dice {
    public static void main(String[] args) {
        Dice dice = new Dice();
        int roll1 = dice.roll();
        int roll2 = dice.roll();
        System.out.println("Roll 1: " + roll1);
        System.out.println("Roll 2: " + roll2);

    }
    public static int roll(){
        int randomNumber = (int)(Math.random() * 6) + 1;
        return randomNumber;
    }
}
