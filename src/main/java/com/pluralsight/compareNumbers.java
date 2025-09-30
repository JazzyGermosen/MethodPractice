package com.pluralsight;

public class compareNumbers {

    public static void main(String[] args) {

        System.out.println( isEven(6));
        System.out.println( isEven(5));

    }
        public static boolean isEven(int number){
            //this if the number is even return true
            //using the modulus operator we can determine the remainder after
            //giving by 2  if there is a remainder its odd
            //if there is no remainder then its even
            if(number % 2 == 0){
                return true;
            }
            return false;
            //return false if its was not even
            // return number % 2 == 0
            // this is an easier way of righting the function above^^^
        }

        public static boolean isPositive(double number){
        if (number > 0){
            return true;
        }
        else{
            return false;
        }
        // return number > 0;


        }


}
