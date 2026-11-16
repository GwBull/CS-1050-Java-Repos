
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
//imports all needed to read and write from a file 

public class DealershipFileTest
{

	public static void main(String[] args)
	{
		File outputFile = new File("cars_output.txt");
		
		//construct a reference to a file called cars output.txt this just prints out where it is 
				
		String absoluteFilePath = gradeFile.getAbsolutePath(); 
				
		// this will be equal to the file path located on the computer where the txt file will be 
		
		System.out.println("File location: " + absoluteFilePath);
		// this is a simple print to the console the path 
		// absolute file path is equal to the file path so it prints out full file path 

	}

}
