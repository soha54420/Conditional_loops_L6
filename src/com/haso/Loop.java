package com.haso;

import java.util.Scanner;

public class Loop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

//        for loop printin 1-n
//        for (int i=0 ; i<=n ;i++){
////            System.out.println(i);
//            System.out.println("Heloo crol world");
//        }

//        while loop
        int i = 1;
        while (i <= n) {
            System.out.println(i);
            System.out.println("No matter how hard u try to escape it will find u again until it is done by u ♨︎_♨︎");
            i += 2;
        }

//        do while loop
//        do {
//            System.out.println(n);
//        } while(n <19);
    }
}

