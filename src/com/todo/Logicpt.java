package com.todo;

import java.util.Scanner;

public class Logicpt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //discount ka program
//        System.out.println("ENTER PRICE N DISCOUNT :");
//        double price = sc.nextDouble();
//        double discount = sc.nextDouble();
//
//        double finalPrice = price - (price * discount / 100);
//        System.out.println("Final price after discount :" +finalPrice);

        //distance betn two pt
//        System.out.println("enter values x1 x2 y1 y2 : ");
//        double x1 = sc.nextDouble();
//        double x2 = sc.nextDouble();
//        double y1 = sc.nextDouble();
//        double y2 = sc.nextDouble();
//
//        double distance = Math.sqrt(
//                (x2 - x1) * (x2 - x1) +
//                (y2 - y1) * (y2 - y1)
//        );
//        System.out.println(distance);

    // 🔔🔔🔔🔔🔔🔔Armstrong number
        System.out.println("Enter num to check arm or not:");
        int num = sc.nextInt();

        int temp = num;
        int sum = 0;

        while(temp > 0){
            int digit = temp % 10;
            sum += digit * digit * digit;
            temp /= 10 ;
        }
        if (sum == num)
            System.out.println("Armstrong");
        else
            System.out.println("Not Armstrong ");
    }
}
