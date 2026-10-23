
import java.util.Scanner;

public class ProjectIteration1AnimalRescue
{

	public static void main(String[] args)
	{
		
		Scanner KeyboardInput = new Scanner(System.in);

		// initialize scanner to get keyboard input from user
		
		int NumberOfPets = getAnimalNumber(KeyboardInput);

		String PetNames[] = new String[NumberOfPets];

		// creates an array called first names and the array length is the amount of pets from the user 
		// using string data type to hold the names of the pets 
				
		double DailyFood[] = new double [NumberOfPets];

		// creates an array and length input from the user using an method \
		// the length should be parallel to the number of pets 
		// to hold the daily food of each do 
		//using a double data type

	}

	public static int getAnimalNumber(Scanner KeyboardInput)
	{
		System.out.println("Please Enter the number of pets: ");
		
		// propmt the user to enter the number of pets 
		
		int NumberOfPets = KeyboardInput.nextInt();

		// assign the user input to a variable called number of pets
		
		return NumberOfPets;

		// return the number of pets to main method on the heap 
		
		// end the number of pets method 

	}

	public static double totalweeklyfood(double DailyFood[], int NumberOfPets)
	{
		double total = 0;

		// insert local varible and set total to 0 

		for (int i = 0; i < NumberOfPets; i++)
		{
			total  = total + DailyFood[i];
		}

		// use a for loop to iterate through the array and add the daily food of each pet to the total variable
		// total is adding each part of the array to the variable 

		total = total * 7; 

		return total;

			// end of the total weekly food method

	}

	public static double CalcAvg (double DailyFood[], int NumberOfPets)
	{
		double total = 0;

		// insert local varible and set total to 0 

		for (int i = 0; i < NumberOfPets; i++)
		{
			total  = total + DailyFood[i];
		}
		// use a for loop to iterate through the array and add the daily food of each pet to the total variable
		// total is adding each part of the array to the variable 

		double averagedailyfood = total / NumberOfPets;

		// calculate the average by dividing the total daily food by the number of pets

		return averagedailyfood;

			// end of the average method

	}

	public static void CompareAvg (double averagedailyfood, double DailyFood[], int NumberOfPets, String petNames[])
	{
		for (int i = 0; i < NumberOfPets; i++)
		{
			if (DailyFood[i] >= averagedailyfood )
			{
				System.out.println("Pet " + petNames[i] + " is above average with a daily food of: " + DailyFood[i]);
			}
			// if the pet's daily food is above average, print out the pet number and its daily food

				else 
			{
				System.out.println("Pet " + petNames[i] + " is below average with a daily food of: " + DailyFood[i]);
			}

			// if the pet's daily food is below average, print out the pet number and its daily food
		}

		// use a for loop to iterate through the array and compare each pet's daily food to the average
		//end the compare average method

	}
	
	

}
