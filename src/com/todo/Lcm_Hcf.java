package com.todo;

import java.util.Scanner;

public class Lcm_Hcf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // System.out.println("Enter a and b to  check lcm  : ");
//        int a = sc.nextInt();
//        int b = sc.nextInt();

//        int lcm = (a * b) / gcd(a, b);
//        System.out.println("LCM is : " +lcm);
//    }
//
//    static int gcd(int a, int b) {
//        if (b == 0) return a;
//        return gcd(b, a % b);

        //HCF
        System.out.println("Enter a and b to  check HCF : ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        System.out.println(a);
    }
}
