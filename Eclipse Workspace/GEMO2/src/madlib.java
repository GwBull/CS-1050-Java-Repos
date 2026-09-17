
import java.util.Scanner;

public class madlib
{

	public static void main(String[] args)
	{
		Scanner KeyboardInputFirstName = new Scanner(System.in);
		
		// tells computer that we are taking in input 

		System.out.println("Please enter a first name: ");
		
		// outputs a prompt for the user to follow 
		
		String First = KeyboardInputFirstName.next();
		
		// this assigns the input from keyboard to a variable
		
		Scanner KeyboardInputLastName = new Scanner(System.in);

		System.out.println("Please enter a last name: ");
		
		String Last = KeyboardInputLastName.next();
		
		Scanner KeyboardInputNoun = new Scanner(System.in);

		System.out.println("Please enter noun: ");
		
		String Noun = KeyboardInputNoun.next();
		
		Scanner KeyboardInputIng = new Scanner(System.in);

		System.out.println("Please enter a noun ending in Ing: ");
		
		String Ing = KeyboardInputIng.next();
		
		Scanner KeyboardInputAdjective = new Scanner(System.in);

		System.out.println("Please enter an Adjective: ");
		
		String Adjective = KeyboardInputAdjective.next();
		
		Scanner KeyboardInputPlace = new Scanner(System.in);

		System.out.println("Please enter a place: ");
		
		String Place = KeyboardInputPlace .next();
		
		Scanner KeyboardInputFavorite = new Scanner(System.in);

		System.out.println("Please enter your Favorite letter: ");
		
		char Favorite = KeyboardInputFavorite.next() .charAt(0);
		
		// uses the first character in the input this is a char data type that is in position zero which is the first one 
		
		System.out.println("Once upon a time, "+First +" " + Last + " was " +Ing+ "through the "+Place+" with a "+Noun+". It was a very funny day. Their favorite letter was "+Favorite+"");

		// this is concatenate by joining together text and variables that were 
		

		

		

		



	}

}
