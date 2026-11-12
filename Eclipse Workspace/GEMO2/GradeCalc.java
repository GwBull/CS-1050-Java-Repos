/*
 *  Name: [George Bull]
 *  Class: CS1050 T/TH)
 *  Description: Guided Exploration 02      
 *  The program will calculate a final grade for this class based on the category weights 
 */

import java.util.Scanner;

//import the scanner needed to take input in from the user

public class GradeCalc {

    public static void main(String[] args) {
       
       final double classparticipationweight = .15;
        final double guidedexplorationweight = .20;
        final double quizzessweight = .20;
        final double projectsweight = .20;
        final double finaldemoweight = .20;

        //Name our constants for the weights of each category these should not change 

        Scanner keyboardInput = new Scanner(System.in);

        // tells the computer every time we want to take input in we will use keyboard input 
        
        System.out.println("Please enter your name: ");

        String name = keyboardInput.nextLine();
        
        // this takes the input from the next line and assigns it to the variable name

        System.out.println("Please enter class participation grade: ");

        double classpartgrade = keyboardInput.nextDouble();

        // this takes in input and assigns it a double value to classpartgrade
        // this will be repeated for each category of grades

        System.out.println("Please enter guided exploration grade: ");
        double guidedgrade = keyboardInput.nextDouble();

        System.out.println("Please enter quizzes grade: ");
        double quizgrade = keyboardInput.nextDouble();

        System.out.println("Please enter projects grade: ");
        double projectsgrade = keyboardInput.nextDouble();

        System.out.println("Please enter final demo grade: ");
        double finaldemograde = keyboardInput.nextDouble();

        // done with getting user input for grades 

        double totalparticipationgrade = classpartgrade * classparticipationweight;
        double totalguidedgrade = guidedgrade * guidedexplorationweight;
        double totalquizgrade = quizgrade * quizzessweight;
        double totalprojectgrade = projectsgrade * projectsweight;
        double totaldemograde = finaldemograde * finaldemoweight;

        // calculated each grade by multiplying grade achieved by the weight 

        double classgrade = totalparticipationgrade + totalguidedgrade + totalquizgrade + totalprojectgrade + totaldemograde;
        
        // this calculates the student final grade by adding them all up 
        
        char classgradeletter = 'A';

       // this makes class grade letter a variable outside of the if
        // this is so its in the whole program not just within that scope 
        // so we can overwrite it when deciding what grade is earned 
        //within this if statment 

        if (classgrade >= 90) {

            classgradeletter = 'A';}

            else if (classgrade >= 80) {

                classgradeletter = 'B';}
            
            else if (classgrade >= 70) {

                classgradeletter = 'C';}

            else if (classgrade >= 60) {

                classgradeletter = 'D';}

            else 

                classgradeletter = 'F';
            }

            // this if statement decides what letter grade is achieved and assigns that to classlettergrade
    
            // this is done by checking the classgrade and comparing to grade categories
    
            // if the grade is greater than 90 its an A that achieved and then goes down 
    
            //else if are so we can check the next category

            System.out.println("students name: " + name);

            // this outputs the students name using concatenation` 

            System.out.println("students final grade is: " + classgrade);

            // this outputs the students final class grade in percent
        
            System.out.println("students letter grade is: " + classgradeletter);

            // this outputs the letter grade


            
}
        








         



    }

}
