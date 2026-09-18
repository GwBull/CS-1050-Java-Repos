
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

        // tells the computer everytime we want to take input in we will use keybaord input 
        
        System.out.println("Please enter your name: ");

        String name = keyboardInput.nextLine();

        // this take the input from the next line and assigns it to the variable name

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

        // 








         



    }

}
