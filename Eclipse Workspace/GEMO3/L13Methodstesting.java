
public class L13Methodstesting
{

	public static void main(String[] args)
	{




	 public static String weightcategory (int Weight);
	 
	 String category ="0";
	 
	 {

	 if (Weight <= 20)
	 {
		 category = "Small";
	 }
	 else if (Weight > 20 && Weight <= 50)
	 {
		 category = "Medium";
	 }
	 else if (Weight > 50 && Weight <= 100)
	 {
		 category = "Large";
	 }
	 else 
	 {
		 category = "Extra Large";
	 }
	 
	 return category;
	 
	 }
	 


	 
	 int DailyFood = 0;

	public static Double Weeklyfood (Double Dailyfood)

	// start method to calculate weekly food

	{
	
	if (Dailyfood >0) 

	// validate input form user using nested if 

	{
		Double Weeklyfood = Dailyfood * 7;

		// calculate weekly food and assign it to Double Weeklyfood

	}
	else 
	{
		System.out.println("invalid");

		// report invalid input to user

	}

	return Weeklyfood;
	
	}

	// return the weekly food calculation

	public static Boolean Validinput (Double Weight) { 

	// VALID INPUT METHOD CREATE
	
	if  (Weight < 0)
	{
		System.out.println("invalid");
		
		return false;}
	
	else
			
		return true;
	
	
	}
	

	 public static boolean PrintSummary ( Boolean Repeat)
	 
	 // boolean changes when amount of animals entered is the same as user input of total animals 
	 
	 {

		if repeat == true

			Syststem.out.println("Sumary of the animal");
			System.out.println("animal name: " + name);
			Syststem.out.println("Weight category: " + category);
			System.out.println("Weekly food: " + Weeklyfood);
			System.out.println("Daily food: " + Dailyfood);
		
			else 
				
		
			return void; 


}
