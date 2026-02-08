package com.haso;

import java.util.Scanner;

public class Charcheck {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        char ch = in.next().trim().charAt(0);
        //trim is used to remove extra space if exist

        if(ch >= 'a' && ch <= 'z'){
            System.out.println("lowercase");
        } else{
            System.out.println("UPPERCASSE");
        }
    }
}
