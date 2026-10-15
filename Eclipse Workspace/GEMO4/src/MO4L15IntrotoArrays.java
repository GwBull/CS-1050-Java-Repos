

	import java.util.Scanner;

	public class MO4L15IntrotoArrays
	{

		public static void main(String[] args)
		{
			
			Scanner KeyboardInput = new Scanner(System.in);

			
			System.out.println("Please Enter the number of students: ");
						
			
			int Studentnumber = KeyboardInput.nextInt();
			
			
			System.out.println("Please Enter the number of grades: ");

			int gradeNumber = KeyboardInput.nextInt();

			
			String firstNames[] = new String[Studentnumber];

			// creates an array called first names and the array length is the amount of students
			// using string data type to hold the first names of the students
					
			double studentGrades[] = new double [gradeNumber];
			
			// creates an array and length is grade numbers
			//using a double data type 
			
			// start the for statement below
			
			for (int count = 0 ; count < Studentnumber; count++)
			
			{
			
			System.out.println("please enter student "+(count+1)+" name:");

			// prompt user to enter student name 
			
			 firstNames[count] = KeyboardInput.next();
			}

			// put the first names into the array firstNames
			// start the for statement to get the grades for each student

			for (int count = 0 ; count < gradeNumber; count++)
			{
				System.out.println("please enter student "+(count+1)+" grade:");

				// prompt user to enter student grade 

				studentGrades[count] = KeyboardInput.nextDouble();

				// put the next keyboard input after the prompt into the array studentGrades
			}

			double average = 0; 
			double total = 0;

			// create variables for average and total to use in the for loop 

			for (int count = 0 ; count < gradeNumber; count++)
			{

				// uses for loop to loop based on array length 

				total = total + studentGrades[count];

				// calculates total by adding each grade in the array studentGrades to the total variable

				average = total / gradeNumber;

				// calculates average by dividing total by the number of grades in the array 
				
			}


		  System.out.println("The average of the grades is: " + average);
		  
		  //prints out final grade using the average for loop above to the console 

		  
		  System.out.println("firstNames: " + firstNames);
			
			//prints out first names and the reference   
			
		  System.out.println("finalGrades: " + studentGrades);
			
			// prints out final grades no contents 
						

		


		

		}



}
