
import java.util.Scanner;

public class GEMO5SimpleRectangleClass
{

	public static void main(String[] args)
	{
		
		 BasicRectangle [] Rectangle = new BasicRectangle [4];

		 // creates an array of 4 slots that can hold data type rectangle of the BasicRectangle class
		 		 
		  Rectangle[0] = new BasicRectangle();

		//creates a new object of the basic rectangle class and puts it in slot 0 of the array

		// puts a new real rectangle in slot 0 of the array

		Rectangle[1] = new BasicRectangle();

		//creates a new object of the basic rectangle class and puts it in slot 1 of the array

		Rectangle[1].setWidth(10);

		// sets the width of the rectangle in slot 1 of the array to 10 using the setWidth method from the basic rectangle class

		Scanner KeyboardInput = new Scanner(System.in); 

		System.out.println("Please set the width of the rectangle is:");

		// prompts user for the input of the width 

		double width = KeyboardInput.nextDouble();

		// sets user input to a variable called width

		System.out.println("please set the length of the rectangle is:");

		//prompts user for the input of the length

		double length = KeyboardInput.nextDouble();

		// sets user input to a variable called length


		Rectangle[0].setWidth(width);

		//sets the width of rectangle in slot 0 of the array
		//using the setwidth method from basic rectangle class
		// we are passing in the user input to set the width of the rectangle in slot 0 of the array
		// we use that method to chnage the private data field of the rectangle in slot 0 of the array to the user input
		//we use . set width to call the method from the basic rectangle class 
		// we use the rectangle[0] to call the object in slot 0 of the array
		// we use the . to call the method from the basic rectangle class
		// the user input set == width is passed into the method 
		// this will chnage the private data feild of the rectangle in slot 0 of the array to the user input

		Rectangle[0].setLength(length);

		//sets the length of rectangle in slot 0 of the array
		//using the setlength method from basic rectangle class
		// we are passing in the user input to set the length of the rectangle in slot
		// we use that method to change the private data field of the rectangle in slot 0 of the array to the user input
		//we use . set length to call the method from the basic rectangle class
		// we use the rectangle[0] to call the object in slot 0 

		double area = Rectangle[0].getArea();

		 double permiter = Rectangle[0].getPermiter();

		 double lengthOfSides = Rectangle[0].getlengthOfSides();

		 // sets area variable to the area of the rectangle in slot 0 of the array
		 
		 System.out.println("the area is "+area);
		 System.out.println("the permiter is "+permiter);
		 System.out.println("the length of sides is "+lengthOfSides);

		 // prints out the area of the rectangle
		 //from the basic rectangle class
		 
		}

	static class BasicRectangle
	
	// implement class name set to BasicRectangle  

	// creates essentially a new data type called BasicRectangle
	
	{
		private double Width = 5;
		
		// set data field or the properties of a circle we need width
		// hardcoded is private double Width = 5; but we can change it to public double Width = 5; and then we can change the width in the main method if we want to 
		
		private double Length =5;
		
		// set data field or the properties of a circle 
		
		{
			
		}
		double getWidth() {

			// method to get the width of the rectangle
			//when we call this method into the main method it will return the width of the rectangle to the main method
		
		return Width;

		// returns the width of the rectangle to the main method when called 
		
		}
		
		double getLength()
		
		{
			
			// method to get the length of the rectangle
			//when we call this method into the main method it will return the length of the rectangle to the main method
			
		return Length; 
		
		//returns the length to the main method
		
		}
			
	
		 double getArea() 

		 // method to get the area of the rectangle
		//when we call this method into the main method it will return the area of the rectangle to the main method
		 
		 {
		
			return Length * Width; 

			// returns the area of the rectangle to the main method when called 
		 
		 }

		 double getPermiter()

		 // method to get the permiter of a rectangle
		//when we call this method into the main method it will return the permiter of the rectangle to the main method

		 {
			 
			 return (Length * 2) + (Width * 2);
			 
			 // returns the permiter of the rectangle to the main method when called 
			 
		 }

		 double getlengthOfSides()

		 // method to get the lenght of a permiter of a rectangle of both sides
		 // when called into the main method it will return the length of the sides of the rectangle to the main method

		 {

			return (Length * 2);
			 
			 // returns the length of the sides of the rectangle to the main method when called 

		 }

		 double setWidth(double Width)

		 // create a method using a setter to set the width of the rectangle to a new value that is passed in when called from the main method

		 {
			
			 this.Width = Width;
			 
			 // sets the width of the rectangle to the value passed in when called from the main method
			 
			 return Width;
			 // returns the width of the rectangle to the main method when called


		 }
		 

			double setLength(double Length)

			 // create a method using a setter to set the length of the rectangle to a new value that is passed in when called from the main method

			 {

			this.Length = Length;
			 
			 // sets the length of the rectangle to the value passed in when called from the main method
			 
			 return Length;
			 // returns the length of the rectangle to the main method when called



		 }

		 

		 
			  
		}
		
			

			
		}

	
	

