package com.todo;

import java.util.Scanner;

public class Area {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

//        //Area of Circle
//        System.out.print("Enter the radius :");
//        double radius = in.nextInt();
//        double area = 3.13 * radius * radius;
//        System.out.println("Area of Circle is : " +area);

        //Area of Triangle
//        System.out.print("Enter base : ");
//        double base = in.nextDouble();
//        System.out.print("Enter Height :");
//        double height = in.nextDouble();
//        double result = (base * height) / 2;
//        System.out.println("Area of Triangle is : " +result);

        //Area of Rectangle
//        System.out.print("Enter Length :");
//        double l = in.nextDouble();
//        System.out.print("Enter Breadth :");
//        double b = in.nextDouble();
//        double area = l * b;
//        System.out.println("Area of Rectangle is :" +area);

//        4. Area of Isosceles Triangle
//        Take equal side a and base b
//        Height = √(a² − (b² / 4))
//        Area = (base × height) / 2

//        System.out.print("Enter equal side (a) : ");
//        double a = in.nextDouble();
//        System.out.print("Enter base (b) :");
//        double b = in.nextDouble();
//        //calculate height
//        double height = Math.sqrt((a*a)-((b*b) / 4));
//        //Area
//        double area = (b * height) / 2;
//        System.out.println("Area of isosceles triangle is : " +area);

        //referances
//        5. Area of Parallelogram
//        Take base b and height h
//        Area = b × h
//        System.out.print("Enter base :");
//        double base = in.nextDouble();
//        System.out.print("Enter Height :");
//        double height = in.nextDouble();
//        double area = base * height;
//        System.out.println("Area of parallelogram is : " +area);


//        6. Area of Rhombus
//        Take diagonals d1 and d2
////        Area = (d1 × d2) / 2
//        System.out.print("Diagonal 1 :");
//        double d1 = in.nextDouble();
//        System.out.print("Diagonal 2 :");
//        double d2 = in.nextDouble();
//        double area = (d1 * d2) / 2;
//        System.out.println("Area of rhombus :" +area);


//        7. Area of Equilateral Triangle
//        Take side a
//        Area = (√3 / 4) × a²
        System.out.println("Enter side 'a' :");
        int a = in.nextInt();
        double area = ((Math.sqrt(3))/4) * (a*a);
        System.out.println("Area of Equilateral Triangle : " +area);

//😎😎😎😎🤓🤓🤓🤓We did it with help of own code n logicGPT🍨🍨🥳🙈💢
    }
}
