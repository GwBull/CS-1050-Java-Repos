
import java.util.Scanner;

public class MO3lecture11UserLogin
{

	public static void main(String[] args)
	{
		Scanner Keyboardinput = new Scanner(System.in);
		
		String correctusername = "Test";
		
		// get correct username string 
		
		String correctpassword  = "p@$$";
		
		// get correct password string 
		
		String username = "UserGuess";
		
		// user place holder for username 
		
		String password = "UserGuessPassword";
		
		//  user place holder for password 
		
		int attempts = 0;
		
		boolean loginsuccess = false; 
		
		while (attempts <= 3 || loginsuccess)
		{
			
			System.out.println("Please enter a Username: ");
		
			username = Keyboardinput.next();
			
			System.out.println("Please enter a Password: ");
			
			password = Keyboardinput.next();
			
				
				if (correctusername != username && correctpassword == password )
				
				System.out.println("Incorrect Username or password ");
			
				else if (correctusername == username && correctpassword != password )
				
				System.out.println("Incorrect Usernmae or password");
			
				else if (correctusername == username && correctpassword == password )
				
				System.out.println("Correct Password Unlocking");
				
				loginsuccess = true ;
			}
			
		
		{
			
			
		}
		
	}
	
}
			
			
			
				
			
			
		
			
		
		
		
		
	
		

	


