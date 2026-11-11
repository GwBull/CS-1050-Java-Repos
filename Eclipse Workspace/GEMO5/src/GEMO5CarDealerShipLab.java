
public class GEMO5CarDealerShipLab
{

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub

	}
	// end of main class


	// start of the car class 
	 static class Car
	 
	{ 
	private double price;
	
	// creates attribute of a car the price 
	// creates an attribute of the car price
	// every car will have a price
	// make it private so that it can only be accessed by the car class
	
	private String make;
	
	// creates attributes of the car make 
	// every car will have a make
	// make it private so that it can only be accessed by the car class
	//to get the make of the car we will need to use a get method to access it from the car class
	//for example if we want to get the make of the car we will need to use the getMake method to access it from the car class
	  
	private String model;
	
	// creates an attribute of the car model
	// every car will have a model
	// make it private so that it can only be accessed by the car class
	//to get the model of the car we will need to use a get method to access it from the car class
	// for example if we want to get the model of the car we will need to use the getModel method to access it from the car class
	// get.make and get.model are methods that will be used to access the make and model of the car from the car class
	
	public void car(String make,String Model,Double Price);
	
	{ 
		this.price = Price;
		this.make = Make;
		this.model = Model;
	}
	// constructor to make a new car 
	 
	 // get price method 
	  double getPrice(){
	  
	  return price;
			  
	}
	  // get make method 
	  String getMake(){
		  
		  return make;
				  
	}
	// end of the get make method
	// if we want to get the make of the car we will need to use the getMake method to access it from the car class
	// for example if we code this in the main method String make = Car.getMake(); this will get the make of the car from the car class and store it in the variable make in the main method
	// then we can use the variable make that is stored back into the main method
	  
	  //get model method 
	  String getModel(){
		  
		  return model;
				  
	}

	double setPrice(double Price){
		
		this.price = Price;
		return price;
	}

	String setMake(String Make){
		// allows the user to set the make of the car object using the setMake method
		this.make = Make;
		// sets the make of the car object to the user input using the this keyword
		return make;
		// returns the make of the car object to the user input using the return keyword

		// if we do .setmake("Subaru") it will set the make of the car object to Subaru and return Subaru
		// we can do car1.setMake("Subaru") and it will set the make of the car object to Subaru and return Subaru
	}

	String setModel(String Model){
		
		this.model = Model;
		return model;
	}
	  
	public void PrintCarDetails(double price, String make, String model) {

		// prints out the details of the car object to the console using the print statement
		
		System.out.println("Price:"+Car.getPrice);
		System.out.println("Model:"+Car.getModle);
		System.out.println("Make:"+Car.getMake);

	}
	
	// print out to console make models and price 
	// start the dealer class
	
	static class Dealership
	//creates a new data type called dealership 
	
	{
		private double lotsize;
		
		private double currentlot;
		
		private String Name;
	
	
	
	public void Dealership(double lotsize,doulbe currentlot,String Name);
	
	{
		this.lotsize = lotsize;
		// sets the lotsize of the dealership object to the user input using the this keyword
		this.currentlot = currentlot;
		this.Name = Name;
	}
	

	 

	

	  
	
			  
	  
	
	
	
}
