

import java.util.Scanner;

public class M03L12Lab1SumMethod {

    public static void main(String[] args) {

// import scanner class and create class for sum method 

Scanner keyboardInput = new Scanner (System.in);

// create and make scanner input KeyboardInput 

System.out.println("please enter the first number: ");

int num1 = keyboardInput.nextInt();

// prompt the user for the first number and assigning it to num1

System.out.println("please enter the second number: ");

int num2 = keyboardInput.nextInt();

//prompt user for the second number and assign is to num2 


int answer = SumOfTwoNumbers (num1, num2);

System.out.println("The sum of the two numbers is: " + answer);

    }

public static int SumOfTwoNumbers (int num1, int num2) {

int result = num1 + num2;

return result; 

}


}