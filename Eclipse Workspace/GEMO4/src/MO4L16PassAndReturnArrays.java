import java.util.Scanner;

public class MO4L16PassAndReturnArrays
{

	public static void main(String[] args)
	
	{
		Scanner KeyboardInput = new Scanner(System.in);

		// initialize scanner to get keyboard input from user
		
		int NumberOfStudents = InputFirstNameNumber(KeyboardInput);
		int NumberOfGrades = InputGradesNumber(KeyboardInput);
		
		//use these methods to use the arrays

		String firstNames[] = new String[NumberOfStudents];

		// creates an array called first names and the array length is the amount of students
		// using string data type to hold the first names of the students
				
		double studentGrades[] = new double [NumberOfGrades];

		// creates an array and length is grade numbers
		//using a double data type

		
		
		
		
		studentnameentry(firstNames, NumberOfStudents, KeyboardInput);
		studentgradesentry(studentGrades, NumberOfGrades, KeyboardInput);
		double average = studentgradesaverage(studentGrades, NumberOfGrades);
		aboveaverage(average,firstNames,studentGrades, NumberOfGrades);
		printgrades(average, firstNames, studentGrades);


	  //end of main method
	}
		

		// start of the ask input method to get the number of students and grades from the user

		public static int InputFirstNameNumber(Scanner KeyboardInput)
		
		{
			

		System.out.println("Please Enter the number of students: ");
					
		
		int Studentnumber = KeyboardInput.nextInt();
		
		
		return Studentnumber;
		
		// end the number of students method 

		}
		
		public static int InputGradesNumber(Scanner KeyboardInput)
		
		{

		System.out.println("Please Enter the number of grades: ");
				
		int gradeNumber = KeyboardInput.nextInt();
		
		return gradeNumber; 
		
		}
		
		// end of ask number of grades method 
		

		
		// start the student data entry method 
		
		public static void studentnameentry(String firstNames[], int NumberOfStudents, Scanner KeyboardInput)
		{
			
		for (int count = 0 ; count < NumberOfStudents; count++)
		{
		System.out.println("please enter student "+(count+1)+" name:");

		
		 firstNames[count] = KeyboardInput.next();

		}
		
	}

		// end of student data entry method

		// start the student grades entry method  

		public static void studentgradesentry(double studentGrades[], int NumberOfGrades, Scanner KeyboardInput)
		{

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
		
		double average = 0; 
		double total = 0;
		

		for (int count = 0 ; count < NumberOfGrades; count++)
		{

			total = total + studentGrades[count];

			average = total / NumberOfGrades;

			// end of student grades average method

			
		}

		return average;
	}

		public static void aboveaverage  (double average, String firstNames[], double studentGrades[], int NumberOfGrades)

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
