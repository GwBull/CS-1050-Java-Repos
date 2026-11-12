import java.util.Scanner;

public class UnitTestProject1AnimalDesign
{

	public static void main(String[] args)
	{

		
		Scanner KeyboardInput = new Scanner(System.in);
		

		// initialize scanner to get keyboard input from user
		
		int NumberOfPets = 3;
		
		// calls the get animal number method and assigns the return of that method to the number of pets variable 

		// this is then used to decide the length of the arrays that will be created to hold the data for each pet

		// creates an array called first names and the array length is the amount of pets from the user 
		// using string data type to hold the names of the pets 
				
		double DailyFood[] = {3.0,4.0,6.0};

		// creates an array called daily food and the array length is the amount of pets from the user
		// using a double data type to hold the daily food of each pet
		
		// expected result should be 4.333333
		// due to the average 

		

		// start the methods 
		
		
		double AverageFood = CalcAvg( DailyFood,  NumberOfPets);
		
		System.out.println("average food is" +AverageFood);
		
	}
		
		public static double CalcAvg ( double DailyFood[], int NumberOfPets)
		{
			double total = 0;

			// insert local variable  and set total to 0 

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
	
	

}
