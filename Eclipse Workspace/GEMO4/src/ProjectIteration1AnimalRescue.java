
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

		enterAnimalData( KeyboardInput, PetNames, weight, DailyFood);

		// fills all the arrays with data from the user.. all three of them 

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

		KeyboardInput.nextLine();

		//clear the enter key for user 
		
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

	public static void enterAnimalData (Scanner KeyboardInput, String[] PetNames,double weight[], double DailyFood[])
	{
		// start the for loop 

		System.out.println("Enter Pet Data Entry Section");

		for (int i = 0; i < PetNames.length; i++)
		{
			System.out.println("What is the name of pet " + (i + 1) + " in the rescue center:");
			
			PetNames[i] = KeyboardInput.nextLine();

		}
		
		// use for loop for pet names to iterate through the array and fill it with data from the user

		for (int G = 0; G < weight.length; G++)
		{
			System.out.println("What is the weight of pet " + (G + 1) + " in the rescue center:");
			
			weight[G] = KeyboardInput.nextDouble();
		}

		// use for loop for pet weights to iterate through the array and fill it with data from the user

		for (int L = 0; L < DailyFood.length; L++)
		{
			System.out.println("How much food does " + PetNames[L] + " eat daily:");
			
			DailyFood[L] = KeyboardInput.nextDouble();

		}
		
		KeyboardInput.nextLine();

		
		}

		// use for loop for pet daily food to iterate through the array and fill it with data from the user
		
		
	}

	// end of the pet names method 

	// start the daily food method 

	public static void DailyFood(int NumberOfPets, Scanner KeyboardInput, String[] PetNames, double DailyFood[])
	{
		for (int i = 0; i < NumberOfPets; i++)
		{
			System.out.println("How much food does " + PetNames[i] + " eat daily:");
			
			DailyFood[i] = KeyboardInput.nextDouble();
		}
		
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

		// reurn void to main becasue th earray has been passed 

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
