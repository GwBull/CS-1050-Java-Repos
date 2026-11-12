
//Add Comments to explain concepts from M05 on classes and objects

public class TestCircleObjectClassIntro
{

	/** Main method */
	public static void main(String[] args)
	{
		System.out.println("Class of " + SimpleCircle1.getShape());
		int totalCircles = SimpleCircle1.getNumberOfObjects();
		System.out.println("Total number of circles: " + totalCircles);

		SimpleCircle1 circle1 = new SimpleCircle1();
		System.out.println("Total number of circles: " + totalCircles);
		System.out.println("Circle 1 radius: " + circle1.getRadius() + " area: " + circle1.getArea());

		SimpleCircle1 circle2 = new SimpleCircle1(25);
		System.out.println("Total number of circles: " + totalCircles);
		System.out.println("Circle 1 radius: " + circle2.getRadius() + " area: " + circle2.getArea());
		System.out.println("Total number of circles: " + totalCircles);
		
		

		// Add code to create a third circle
		// Call the method to print the number of circles
		// set the radius to a new value
		// print the area of the third circle

	}
}

class SimpleCircle1
{
	private double radius;

	private static int numberOfObjects = 0;
	private static String shape = "circle";

	/** Construct a circle with radius 1 */
	public SimpleCircle1()
	{
		radius = 1;
		numberOfObjects++;
	}

	// fix the code below.
	public SimpleCircle1(double radius)
	{
		this.radius = radius;
		numberOfObjects++;
	}

	public double getRadius()
	{
		return radius;
	}

	// fix the code below.
	public void setRadius(double radius)
	{
		this.radius = radius;
	}

	public double getArea()
	{
		return radius * radius * Math.PI;
	}

	public static int getNumberOfObjects()
	{
		return numberOfObjects;
	}

	public static String getShape()
	{
		return shape;
	}
	 
	
}

