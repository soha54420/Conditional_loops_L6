package com.todo;

import java.util.Scanner;

public class Surface_area {
    public static void main(String[] args) {
        //cylinder ka
      Scanner in = new Scanner(System.in);
//        System.out.print("Enter radius :");
//        int radius = in.nextInt();
//        System.out.print("Enter height :");
//        int height = in.nextInt();
//        double result = 2 * 3.14 * radius * height;
//        System.out.println("Surface area of cyclinder :" +result);

        //cube ka
        System.out.print("Enter side a :");
        int side = in.nextInt();
        double cube = (6 * (side * side));
        System.out.println("Surface area of cube : " +cube);



    }
}
