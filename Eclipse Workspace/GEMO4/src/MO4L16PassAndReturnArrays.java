import java.util.Scanner;

public class MO4L16PassAndReturnArrays
{

	public static void main(String[] args)
	
	{
		Scanner KeyboardInput = new Scanner(System.in);

		// initialize scanner to get keyboard input from user

		String firstNames[] = new String[Studentnumber];

		// creates an array called first names and the array length is the amount of students
		// using string data type to hold the first names of the students
				
		double studentGrades[] = new double [gradeNumber];

		// creates an array and length is grade numbers
		//using a double data type

		
		
		askinput(firstNames,studentGrades);
		studentnameentry(firstNames);
		studentgradesentry(studentGrades);
		double average = studentgradesaverage(studentGrades);
		printgrades(average);
		aboveaverage(average,firstNames,studentGrades);


	  //end of main method
	}
		

		// start of the ask input method to get the number of students and grades from the user

		public static void askinput(String firstNames[], double studentGrades[])
		{

		System.out.println("Please Enter the number of students: ");
					
		
		int Studentnumber = KeyboardInput.nextInt();
		
		
		System.out.println("Please Enter the number of grades: ");

		int gradeNumber = KeyboardInput.nextInt();

		// end the input method 

		}

		
		// start the student data entry method 
		
		public static void studentnameentry(String firstNames[])
		{
			Scanner KeyboardInput = new Scanner(System.in);


		for (int count = 0 ; count < Studentnumber; count++)
		
		{
		
		System.out.println("please enter student "+(count+1)+" name:");

		// prompt user to enter student name 
		
		 firstNames[count] = KeyboardInput.next();

		}
		
	}

		// end of student data entry method

		// start the student grades entry method  

		public static void studentgradesentry(double studentGrades[])
		{

		for (int count = 0 ; count < gradeNumber; count++)
		{
			System.out.println("please enter student "+(count+1)+" grade:");

			// prompt user to enter student grade 

			studentGrades[count] = KeyboardInput.nextDouble();

			// put the next keyboard input after the prompt into the array [studentGrades]

			// end of student grades entry method



		}

	}

		// start the student grades average method

		public static double studentgradesaverage (double studentGrades[])
		{
		
		double average = 0; 
		double total = 0;
		

		for (int count = 0 ; count < gradeNumber; count++)
		{

			// uses for loop to loop based on array length 

			total = total + studentGrades[count];

			// calculates total by adding each grade in the array studentGrades to the total variable

			average = total / gradeNumber;

			return average;

			// calculates average by dividing total by the number of grades in the array 

			// end of student grades average method

			
		}

	}

		public static void aboveaverage  (double average, String firstNames[], double studentGrades[])

		{
			for (int count = 0 ; count < gradeNumber; count++)
			{
				if (studentGrades[count] > average)
				
					System.out.println(firstNames[count] + " has a grade above the average of " + average);
				
			}
		}



		{

		public static void printgrades (double average)
		{
		System.out.println("The average of the grades is: " + average);
		  
		//prints out final grade using the average for loop above to the console 

		System.out.println("firstNames: " + firstNames);

		//prints out first names and the reference

		System.out.println("finalGrades: " + studentGrades);

		// prints out final grades no contents 

		// end of print average method

		}

		
					

	}

}

// end of main class
