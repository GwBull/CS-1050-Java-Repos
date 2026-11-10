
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
	// constructor to make a new car
	
	{ 
		this.price = price;
		this.make = make;
		this.model = model;
	}
	// constructor to make a new car 
	// if we want to make a new car we will need to use the constructor to make a new car
	// for example if we want to make a new car we will need to use the constructor
	// to make a new car we will use the consturtor car(String make,String Model,Double Price);
	//this will create a new car with the make, model and price that we specify when we call the constructor
	 
	 // get price method 
	  double getPrice(){
	  
	  return price;
	  // returns the price of the car to the main method when called
	  // for example if we want to get the price of the car we will need to use the getPrice method to access it from the car class
	  // double getPrice() is a method that will be used to access the price of the car from the car class
	  //in code this will look like this double price = Car.getPrice();
	  // this will get the price of the car from the car class and store it in the variable price in the main method
	  // we can then use the variable price that is stored back into the main
	  }
			  
	}
	  // get make method 
	  String getMake(){
		  
		  return make;
				  
	}
	  
	  //get model method 
	  String getModel(){
		  
		  return model;
				  
	}
	  
	public void PrintCarDetails() {
		
		System.out.println("Price:"+Car.getPrice);
		System.out.println("Model:"+Car.getModle);
		System.out.println("Make:"+Car.getMake);

	}
	
	// print out to console make models and price 
	// start 
	
	static class Dealership
	
	{
		private double lotsize;
		
		private double currentlot;
		
		private String Name;
	
	
	
	public void Dealership(double lotsize,doulbe currentlot,String Name);
	
	{
		this.lotsize = lotsize;
		this.currentlot = currentlot;
		this.Name = Name;
	}
	

	 

	

	  
	
			  
	  
	
	
	
}
