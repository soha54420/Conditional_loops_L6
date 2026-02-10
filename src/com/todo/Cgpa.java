package com.todo;

import java.util.Scanner;

public class Cgpa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no. of Subject :");
        int sub = sc.nextInt();
        double sum = 0;

        for (int i = 1; i<=sub ; i++){
            System.out.println("Enter Marks for subjects:");
            sum +=sc.nextDouble();
        }
        System.out.println("CGPA : " +sum / sub);

    }
}
