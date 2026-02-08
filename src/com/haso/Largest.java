package com.haso;

import java.util.Scanner;

public class Largest {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n1 = in.nextInt();
        int n2 = in.nextInt();
        int n3 = in.nextInt();
        int n4 = in.nextInt();

        int max = n1;
        if(n2 > max){
            max = n2;
        } if (n3 > max) {
            max = n3;
        } if (n4>max) {
            max = n4;
        }
        System.out.println(max);
    }
}
