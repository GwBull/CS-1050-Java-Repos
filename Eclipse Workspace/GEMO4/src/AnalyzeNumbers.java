
import java.util.Scanner;

public class AnalyzeNumbers
{

	public static void main(String[] args)
	{
		
		Scanner KeyboardInput = new Scanner(System.in);

		
		System.out.println("Please Enter the number of students: ");
					
		
		int Studentnumber = KeyboardInput.nextInt();
		
		
		System.out.println("Please Enter the number of grades: ");

		int gradeNumber = KeyboardInput.nextInt();

		
		String firstNames[] = new String[Studentnumber];
		
		// creates an array and the array length is the amount of students
		
		double studentGrades[] = new double [gradeNumber];
		
		// creates an array and length is grade numbers
		
		// start the for statement 
		
		for (int count = 0 ; count <= Studentnumber; count++)
		
		{
		
		System.out.println("please enter student "+(count+1)+" name:");
		
		 firstNames[count] = KeyboardInput.next();
		}
		
		
		
		
		
		
		
		
		
		
	  }
	

	}


