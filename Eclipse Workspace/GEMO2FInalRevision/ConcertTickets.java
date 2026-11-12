/*
 *  Name: [George Bull]
 *  Class: CS1050 T/TH)
 *  Description: Guided Exploration 02      
 *  The program will calculate a Concert ticket prices based on section 
 */

import java.util.Scanner;

public class ConcertTickets {

    public static void main (String[] args) {

        System.out.println("Please enter the Section Character (F,C,S,U):  ");

        //m prompt user for input of seat section 

        Scanner KeyboardInput = new Scanner(System.in);

        char seatsection = KeyboardInput.next().charAt(0);

        // assign the character inputed from the user as the users seat section

        seatsection = Character.toUpperCase(seatsection);

        // makes Character inputed Upper case

        if (seatsection == 'F') {

            System.out.println("you have selected valid Section F");
            
        }

            else if (seatsection == 'C')

                System.out.println("you have selected valid Section C");

            else if (seatsection == 'S')

                System.out.println("you have selected valid Section S");
            
            else if (seatsection == 'U')

                System.out.println("you have selected valid section U");
            
            else 

                System.out.println("you have selected a invalid section please try again");
        

        // If statement that checks if the system is valid the Lab asked to determine if its valid 
        // if user enter the the wrong character this should check it
        // we explicitly casted it to be a Char above so it should work 
        
      
        int rowprice = 0;
        
        // int variables because of scope 
        
        System.out.println("please enter the Row number 1-60");

        // gets the row number from the user

        Scanner keyboardInput = new Scanner(System.in);

        double rownumber = keyboardInput.nextDouble();

        // get user input of row for in a double form

        if (rownumber <=60 && rownumber >= 31){

            System.out.println("Price for this ticket is 200$");

             rowprice = 200;}

            else if (rownumber <= 30 && rownumber >= 16 ){
                System.out.println(" price for this ticket is 300$");

                 rowprice = 300;}

            else if (rownumber <= 15 ){

                System.out.println("the price of this ticket is 450$");

                 rowprice = 450;}
            
            else {

                System.out.println("invalid row number!");}


            // this if statement checks what the row number is based on the number input 
            // after it checked that it assigns price based on what was selected
            // if its invalid it will say invalid using else 
            // this uses ifs to check and assigning the price 

        
        System.out.println("the section you selected is " + seatsection);

        // prints the section the user selected back out 
        
        System.out.println("the row number you chose is " + rownumber);

        // prints out the row number the user selected back out

        System.out.println("the price of your ticket is " + rowprice);

        // prints out the price of the selected row back out 


        }








    }
