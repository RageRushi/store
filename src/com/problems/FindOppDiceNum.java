package com.problems;

import java.util.Scanner; // Question - Find opposite of dice number

public class FindOppDiceNum {
    public static void main(String[] args) { // addition of 2 opposite dice numbers is 7 for ex. 1 <-> 6, 2 <-> 5, 3 <-> 4.
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter num:" );
        int a = sc.nextInt();
        int ans = 7 - a;
        System.out.println("Opposite of Dice: "+ ans);
    }
}
