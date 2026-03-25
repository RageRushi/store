package com.problems;

import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number:");
        int num = sc.nextInt();

        int sum = 0;

        for(int i = 1; i <= 10; i++){
            sum = num * i;
            System.out.println(sum);
        }
    }
}
