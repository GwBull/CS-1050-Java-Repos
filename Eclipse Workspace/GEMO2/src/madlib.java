/*
 *  Name: [George Bull]
 *  Class: CS1050 T/TH)
 *  Description: Guided Exploration 02      
 *  The program make a mad lib story based on user input 
 */


import java.util.Scanner;

public class madlib
{

	public static void main(String[] args)
	{
		Scanner KeyboardInput = new Scanner(System.in);
		
		// tells computer that we are taking in input only needs to be done once at the top of the program

		System.out.println("Please enter a first name: ");
		
		// outputs a prompt for the user to follow 
		
		String First = KeyboardInput.next();
		
		// this assigns the input from keyboard to a variable

		System.out.println("Please enter a last name: ");
		
		String Last = KeyboardInput.next();
		
		System.out.println("Please enter noun: ");
		
		String Noun = KeyboardInput.next();
		
		System.out.println("Please enter a noun ending in Ing: ");
		
		String Ing = KeyboardInput.next();
		
		System.out.println("Please enter an Adjective: ");
		
		String Adjective = KeyboardInput.next();
		
		System.out.println("Please enter a place: ");
		
		String Place = KeyboardInput.next();
		
		System.out.println("Please enter your Favorite letter: ");
		
		char Favorite = KeyboardInput.next() .charAt(0);
		
		// uses the first character in the input this is a char data type that is in position zero which is the first one 
		// above we just keep repeating the same steps to take in input and then assigning the to a variable 
		
		System.out.println("Once upon a time, "+First +" " + Last + " was " +Ing+ "through the "+Place+" with a "+Noun+". It was a very funny day. Their favorite letter was "+Favorite+"");

		// this is concatenate by joining together text and variables that were given by the user to create a story.
		// program end 
		

		

		

		



	}

}
