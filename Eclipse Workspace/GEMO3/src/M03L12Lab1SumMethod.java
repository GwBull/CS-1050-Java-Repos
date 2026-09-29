



import java.util.scanner;

public class M03L12Lab1SumMethod {

    public static void main(String[] args) {

// import scanner class and create class for sum method 

Scanner keyboardInput = new Scanner (System.in);

// create and make scanner input KeyboardInput 

System.out.println("please enter the first number ");

num1 = keyboardInput.nextInt();

// prompt the user for the first number and assing it to num1

System.out.println("please enter the second number ");

num2 = keyboardInput.nextInt();

//prompt user for the second number and assign is ot num2 


answer = SumOfTwoNumbers (num1, num2);

system.out.println("The sum of the two numbers is: " + answer);

    }

public static int SumOfTwoNumbers (int num1, int num2) {

result = num1 + num2;

return result 

}


}