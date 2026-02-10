package com.todo;

import java.util.Scanner;

public class Volume {
    public static void main(String[] args) {
//        14. Volume of Cone
//        Take radius r and height h
//        Formula: (1/3) × π × r² × h
        Scanner in = new Scanner(System.in);
//        System.out.println("Enter Radius :");
//        int radius = in.nextInt();
//        System.out.println("Enter Height :");
//        int height = in.nextInt();
//        double vol = ((double) 1 / 3) * 3.14 * radius * radius * height ;
//        System.out.println("Volume of cone :" +vol);


//        15. Volume of Prism
//            Volume = Base Area (l*b) × Height
//        Scanner in = new Scanner(System.in);
//        System.out.print("Enter length :");
//        int l = in.nextInt();
//        System.out.print("Enter breadth : ");
//        int b = in.nextInt();
//        double base_area = l * b ;
//        System.out.println("Base area :" +base_area);
//        System.out.print("Enter height :");
//        int height = in.nextInt();
//        double vol = base_area * height ;
//        System.out.println("Volume of prism :" +vol);

//        16. Volume of Cylinder
//        Take radius r and height h
//        Volume = π × r² × h
//        System.out.print("Enter radius :");
//        int radius = in.nextInt();
//        System.out.print("Enter Height :");
//        int height = in.nextInt();
//        double vol = 3.14 * radius * radius * height;
//        System.out.println("Volume of cylinder : " +vol);

//        17. Volume of Sphere
//        Take radius r
//        Volume = (4/3) × π × r³
//        System.out.print("Enter radius :");
//        int radius = in.nextInt();
//        double vol = ((double) 4 / 3) * 3.14 * radius * radius * radius;
//        System.out.println("Volume of sphere : " +vol);


//            18. Volume of Pyramid
//            Volume = (1/3) × Base Area × Height
        System.out.print("Lenght :");
        int l = in.nextInt();
        System.out.print("Breadth : ");
        int b = in.nextInt();
        double area = l * b ;
        System.out.print("Enter height :");
        int h = in.nextInt();
        double vol = ((double) 1/3 ) * area * h;

        System.out.println("Base Area :" +area);
        System.out.println("Volume of pyramid : " +vol);

    }
}
