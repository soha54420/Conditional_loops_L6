package com.haso;

public class Conditn {
    public static void main(String[] args){
        int salary = 24566;
//        if(salary > 10000){
//            salary = salary + 2000;
//        } else{
//            salary = salary + 1000;
//        }

        if (salary > 17000){
            salary += 5020;
        } else if(salary < 25000 ){
            salary -= 2000;
        }else {
            salary =+ 3000;
        }
        System.out.println((salary));
    }
}
