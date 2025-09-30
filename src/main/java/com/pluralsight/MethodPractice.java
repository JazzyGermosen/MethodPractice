package com.pluralsight;

public class MethodPractice {
    //this will be the method we will call our other methods from
    public static void main(String[] args) {

        //Create variables for first and last name
        String first = "Alex";
        String last = "Johnson";

        //run formatName and store it in fullname
        String fullname = formatName(first, last);

        // print out full name
        System.out.println(fullname);

        // This takes the first
        public static String formatName(String first, String last){
            return last +" + first +";

        }

    }
}
