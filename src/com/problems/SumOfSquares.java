package com.problems;

public class SumOfSquares {
    public static void main(String[] args) {

        int a = 2;
        int c = 0;
        int sum = 0;

        for (int i = 1; i <= a; i++){
            c = i * i;
            sum = sum + c;
        }
        System.out.println(sum);
    }
}
