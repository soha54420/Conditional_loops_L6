package com.haso;

public class Counting_occurrences {
    public static void main(String[] args) {
        int n = 234353;
        int count = 0;

        while(n > 0){
            int rem = n % 10;
            if(rem == 3){
                count++;
            }
           n /=10 ; //n = n / 10;
        }
        System.out.println(count);
    }
}
// so basically this program counts the (rem==3)
// whatever repeated num you want to count >.-