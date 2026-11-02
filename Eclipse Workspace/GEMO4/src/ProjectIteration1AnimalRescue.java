
import java.util.Scanner;

public class ProjectIteration1AnimalRescue
{

	public static void main(String[] args)
	{

		Scanner KeyboardInput = new Scanner(System.in);
		

		// initialize scanner to get keyboard input from user
		

		int NumberOfPets = getAnimalNumber(KeyboardInput);


		// calls the get animal number method and assigns the return of that method to the number of pets variable 

		// this is then used to decide the length of the arrays that will be created to hold the data for each pet

		String PetNames[] = new String[NumberOfPets];

		// creates an array called first names and the array length is the amount of pets from the user 
		// using string data type to hold the names of the pets 
				
		double DailyFood[] = new double [NumberOfPets];

		// creates an array called daily food and the array length is the amount of pets from the user
		// using a double data type to hold the daily food of each pet

		double weight[] = new double[NumberOfPets];

		// creates an array called weight and the array length is the amount of pets from the user

		// start the methods 

		PetNames( NumberOfPets, KeyboardInput);

		// fills the pet names array with data from the user

		getweight(weight, NumberOfPets, KeyboardInput);

		// fills the weight array with data from the user

		DailyFood( NumberOfPets, KeyboardInput, PetNames);

		// fills the daily food array with data from the user
		
		// after these methods the arrays should be filled with datd from the user and parallel to each other

		weeklyFood(DailyFood, NumberOfPets);

		// calls the weekly food method to calculate the weekly food of each pet and print it to the console


		double totalweeklyfood = totalweeklyfood(DailyFood, NumberOfPets);

		// calls the total weekly food method to calculate the total weekly food for all animals and assigns whats returned to a variable called total weekly food
		
		double AverageDailyFood = CalcAvg(DailyFood, NumberOfPets);

		// calls the average daily food method to calculate the average daily food for all animals and assigns whats returned to a variable called average daily

		double averageWeight = getaverageweight(weight, NumberOfPets);

		// calls the average weight method to calculate the average weight for all animals and assigns whats returned to a variable called average weight'

		compareaverageweight(weight, NumberOfPets, averageWeight);

		// call compare average weight method to compare each pet's weight to the average weight and print out if they are above or below average

		CompareAvgfood(AverageDailyFood, DailyFood, NumberOfPets, PetNames);

		// call compare average food method to compare each pet's daily food to the average daily food and print out if they are above or below average

	}

	public static int getAnimalNumber(Scanner KeyboardInput)
	{
		System.out.println("Please Enter the number of pets: ");
		
		// prompt the user to enter the number of pets 
		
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

	public static void CompareAvgfood (double averagedailyfood, double DailyFood[], int NumberOfPets, String petNames[])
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
	

	//start of pet names method

	public static String[] PetNames(int NumberOfPets, Scanner KeyboardInput)
	{
		
		String PetNames[] = new String[NumberOfPets];

		// create an array called pet names that gets returned 
		// start the for loop 

		System.out.println("Enter Pet Name Section");

		for (int i = 0; i < NumberOfPets; i++)
		{
			System.out.println("What is the name of pet " + (i + 1) + "in the rescue center:");
			
			PetNames[i] = KeyboardInput.nextLine();
		}
		
		return PetNames;
	}

	// end of the pet names method 
	// start the daily food method 

	public static double[] DailyFood(int NumberOfPets, Scanner KeyboardInput, String[] petNames)
	{
		double DailyFood[] = new double[NumberOfPets];

		for (int i = 0; i < NumberOfPets; i++)
		{
			System.out.println("How much food does " + petNames[i] + " eat daily:");
			
			DailyFood[i] = KeyboardInput.nextDouble();
		}
		
		return DailyFood;
	}

	// end of the daily food method
	// start of the weekly food method

	public static void weeklyFood(double DailyFood[], int NumberOfPets)
	{
		double WeeklyFood[] = new double[NumberOfPets];
		
		for (int i = 0; i < NumberOfPets; i++)
		{
			
			WeeklyFood[i] = DailyFood[i] * 7;
			
			
			System.out.println("Pet " + (i + 1) + " eats " + WeeklyFood[i] + " units of food weekly.");
		}

		
		
	}

	// end of the weekly food method
	// start of the weight method

	public static void getweight(double weight[], int NumberOfPets,Scanner KeyboardInput)
	{		
		for (int i = 0; i < NumberOfPets; i++)
		{
			System.out.println("What is the weight of pet " + (i + 1) + "in the rescue center");
			
			weight[i] = KeyboardInput.nextDouble();
			
			//store the eight of each pet in a weight array 
		}

	}

	// end of the weight method
	// start of the average weight method

	public static double getaverageweight(double weight[], int NumberOfPets)
	{
		double totalWeight = 0;

		//set local totalWeight to zero
		// start for loop to go through and get average weight 
		
		for (int i = 0; i < NumberOfPets; i++)
		{
			
			totalWeight = totalWeight + weight[i];
			
		}
		
		double averageWeight = totalWeight / NumberOfPets;
		
		System.out.println("The average weight of the pets is: " + averageWeight);

		return averageWeight;
	}

	// end of the average weight method
	// start of the compare average weight method

	public static void compareaverageweight(double weight[], int NumberOfPets, double averageWeight)
	{
		
		
		for (int i = 0; i < NumberOfPets; i++)
		{
			if (weight[i] >= averageWeight)
			{
				
				System.out.println("Pet " + (i + 1) + " is above or at the average weight.");
				
			}
			else if (weight[i] < averageWeight)
			{
				
				System.out.println("Pet " + (i + 1) + " is below average weight.");
			}
			
			
		}
	}

	// end of the compare average weight method
	

}

//end of class/file
