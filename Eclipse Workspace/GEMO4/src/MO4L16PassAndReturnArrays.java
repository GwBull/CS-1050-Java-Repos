import java.util.Scanner;

public class MO4L16PassAndReturnArrays
{

	public static void main(String[] args)
	
	{
		Scanner KeyboardInput = new Scanner(System.in);

		// initialize scanner to get keyboard input from user
		
		int NumberOfStudents = InputFirstNameNumber();
		int NumberOfGrades = InputGradesNumber();
		
		//use these methods to use the arrays

		String firstNames[] = new String[NumberOfStudents];

		// creates an array called first names and the array length is the amount of students
		// using string data type to hold the first names of the students
		// we need the number of students to create the array length first then create the array 
				
		double studentGrades[] = new double [NumberOfGrades];

		// creates an array and length is grade numbers
		//using a double data type
		//same as above 

		
		studentnameentry(firstNames, NumberOfStudents);
		studentgradesentry(studentGrades, NumberOfGrades);
		double average = studentgradesaverage(studentGrades, NumberOfGrades);
		printgrades(average, firstNames, studentGrades);
		aboveaverage(average,firstNames,studentGrades, NumberOfGrades);


	  //end of main method
	
	  // start methods 

	}
		

		// start of the ask input method to get the number of students and grades from the user

		public static int InputFirstNameNumber()
		
		{
			
		Scanner KeyboardInput = new Scanner(System.in);


		System.out.println("Please Enter the number of students: ");
					
		
		int Studentnumber = KeyboardInput.nextInt();
		
		
		return Studentnumber;
		
		// end the number of students method 

		}
		
		public static int InputGradesNumber()
		
		{

		Scanner KeyboardInput = new Scanner(System.in);

		System.out.println("Please Enter the number of grades: ");
				
		int gradeNumber = KeyboardInput.nextInt();
		
		return gradeNumber; 
		
		}
		
		// end of ask number of grades method 
		
		// start the student data entry method 
		
		public static void studentnameentry(String firstNames[], int NumberOfStudents)
		{
			Scanner KeyboardInput = new Scanner(System.in);

		for (int count = 0 ; count < NumberOfStudents; count++)

		{
		System.out.println("please enter student "+(count+1)+" name:");

		
		 firstNames[count] = KeyboardInput.next();

		}
		
	}

		// end of student data entry method

		// start the student grades entry method  

		public static void studentgradesentry(double studentGrades[], int NumberOfGrades)
		{
			Scanner KeyboardInput = new Scanner(System.in);

		for (int count = 0 ; count < NumberOfGrades; count++)
		{
			System.out.println("please enter student "+(count+1)+" grade:");

			studentGrades[count] = KeyboardInput.nextDouble();

			// put the next keyboard input after the prompt into the array [studentGrades]

			// end of student grades entry method



		}

	}

		// start the student grades average method

		public static double studentgradesaverage (double studentGrades[], int NumberOfGrades)
		{
		 
		double total = 0;
		

		for (int count = 0 ; count < NumberOfGrades; count++)
		{

			total = total + studentGrades[count];
			// adds the grades in the array to the total variable
			//close for loop to calculate the total of the grades in the array
		}

			double average = total / NumberOfGrades;

			// calculates the average of the grades in the array by using the total variable and dividing it by the number of grades

			return average;

			// returns the average to the main method to be used in the printgrades method

		}

		// end of student grades average method

		public static void aboveaverage (double average, String firstNames[], double studentGrades[], int NumberOfGrades)

		{
			for (int count = 0 ; count < NumberOfGrades; count++)
			{
				if (studentGrades[count] > average)
				
					System.out.println(firstNames[count] + " has a grade above the average");

					else 

						System.out.println(firstNames[count] + " has a grade below the average");
				
			}
		}


		public static void  printgrades (double average, final String firstNames[], final double studentGrades[])
		{
		System.out.println("The average of the grades is: " + average);

		System.out.println("firstNames: " + firstNames);

		//prints out first names and the reference

		System.out.println("finalGrades: " + studentGrades);

		// prints out final grades no contents 

		// end of print average method

		

		
					

	}

}

// end of main class
