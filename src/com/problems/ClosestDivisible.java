package com.problems;

public class ClosestDivisible {
    public static void main(String[] args) {

        int n = 8;
        int m = 77;
        int div = m / n;
        int remender = m % n; // Find remender
         System.out.println("Remender: "+ remender);
        System.out.println(div);

        int smallDiv = n * div; // to find smallest divisible number
        int largeDiv = smallDiv + n; // to find largest divisible number
        System.out.println("Smallest divisible number: "+smallDiv);
        System.out.println("Largest divisible number: "+largeDiv);

        int a = largeDiv - m;
      //  int b = smallDiv + remender;
        if( a > remender) {
            System.out.println("Closest Divisible is: " + smallDiv);
        } else if ( a == remender) {
            System.out.println("smallest and largest divisible number have same distance");
        }else {
            System.out.println("Closest divisible is: "+largeDiv);
        }
    }
}
