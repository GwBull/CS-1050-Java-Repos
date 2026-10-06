

import java.util.Scanner;

public class M03L12Lab1SumMethod {

    public static void main(String[] args) {

// import scanner class and create class for sum method 

Scanner keyboardInput = new Scanner (System.in);

// create and make scanner input KeyboardInput 

System.out.println("please enter the maximum number: ");

int max = keyboardInput.nextInt();

// prompt the user for the max number and assigning it to max
 
int answer = sumOfMaxnumber (max);

System.out.println("The sum of the numbers is: " + answer);

    }

public static int sumOfMaxnumber (int max) {
	
	int sum = 0; 

for (int i = 1; i <= max; i++)
	
	sum = sum +i;
 
return sum; 

}


}