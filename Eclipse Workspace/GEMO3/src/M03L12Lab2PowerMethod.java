
import java.util.Scanner;

public class M03L12Lab2PowerMethod {

    public static void main(String[] args) {

        Scanner keyboardInput = new Scanner(System.in);

        // initialize scanner input for user input and equal to keyboardInput

    System.out.println("welcome to the Power Program using A Method");

    System.out.println("Please enter the base number: ");

    int base = keyboardInput.nextInt();

    //prompt user for the base and assign is to integer base  

    System.out.println("Please enter the exponent number: ");

    int exponent = keyboardInput.nextInt();

    // prompt user for exponent input and assign it to exponent 

    int solve = powercalculation (exponent , base);

    // uses method power method to calculate a power of two numbers given 

    System.out.println("the asnwer to the base and exponents given are "+solve );

    //prints out the answer to console 

    }


    public static int powercalculation (int exponent , int base) 

    {
        int start = 1;

        // this is the starting number for the power multiplication
        // anything multiplied by one is itself so its the right starting point 

        for (double count = 1; count <= exponent; count++) 

        

        // set count equal to one 
        // while count is less than or equal to exponent keep running through loop
        // update count

        // each time through the loop [ it gets multiplied by the base one more time 
        // second pass: start = (previous result) * base   (base to the power of 2)
        // third pass: start = (previous result) * base   (base to the power of 3)

        start = start * base;

        // start is equal to one when multiplied by the base it will equal itself 
        // second time through the loop its multiplies itself by itself like to the power of two 
        // then that answer multiplied by the base for the third time and so on an so forth 
        // count get update and when the count is bigger than the exponent its stops 
        // exponent is given to us by the user and then used by the algorithm to create an output 

        

        return start;

        // return start which is the answer back to main program 


    }
}

