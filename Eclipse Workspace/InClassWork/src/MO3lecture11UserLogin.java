
import java.util.Scanner;

public class MO3lecture11UserLogin
{

	public static void main(String[] args)
	{
		Scanner Keyboardinput = new Scanner(System.in);
		
		//import scanner 
		
		String correctusername = "Test";
		
		// get correct user name string 
		
		String correctpassword  = "p@$$";
		
		// get correct password string 
		
		String usernameguessed = "UserGuess";
		
		// user place holder for user name 
		
		String passwordguessed = "UserGuessPassword";
		
		//  user place holder for password 
		
		int attempts = 0;
		
		int attemptsallowed  = 3 ;
		
		boolean loginsuccess = false; 
		
		while (attempts <= attemptsallowed || loginsuccess)
		{
			
			System.out.println("Please enter a Username: ");
		
			usernameguessed = Keyboardinput.next();
			
			System.out.println("Please enter a Password: ");
			
			passwordguessed = Keyboardinput.next();
			
			attempts++;
			
			if (usernameguessed.equals(correctusername));
			
				System.out.println("Correct Username");
				
				if (passwordguessed.equals(correctpassword));
				
					System.out.println("Correct password");
					
			
				// was only able to get the Loop to run once when the correct is entered for both 
				
				
			
			
			
				
				
			}
			
		
		{
			
			
		}
		
	}
	
}
			
			
			
				
			
			
		
			
		
		
		
		
	
		

	


