
public class GEMO5SimpleRectangleClass
{

	public static void main(String[] args)
	{
		
		 BasicRectangle [] Rectangle = new BasicRectangle [4];
		 		 
		  Rectangle[0] = new BasicRectangle();

		// puts a new real rectnagle in slot 0 of the array

		 double area = Rectangle[0].getArea();

		 // sets area varibale to the area of the rectangle in slot 0 of the array
		 
		 System.out.println("the area is "+area);

		 // prints out the area of the rectangle
		 //from the basic rectangle class
		 
		}

	static class BasicRectangle
	
	// implement class name set to BasicRectangle 
	
	{
		private double Width = 5;
		
		// set data field or the properties of a circle we need width 
		
		private double Length =5;
		
		// set data field or the properties of a circle 
		
		{
			
		}
		double getWidth() {
		
		return Width;
		
		}
		
		double getLength() {
			
		return Length; 
		
		}
			
	
		 double getArea() 
		 
		 {
		
			return Length * Width; 
			  
		}
		
			

			
		}

	
	}

