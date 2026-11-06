
import java.util.Scanner;
//bring in scanner class 

public class GEMO5CarDealerShipLab
{

	public static void main(String[] args)
	{
	// MAIN MEHTOD NOTHING TO SEE HERE
	}
	// end of main class


	// start of the car class 
	 static class Car
	 
	{ 
	private double price;
	
	// creates attribute of a car the price 
	
	private String make;
	
	// creates attributes of the car make 
	  
	private String model;
	
	// creates an attribute of the car model
	
	public  Car (String Make,String Model,Double Price)
	
	{ 
		this.price = Price;
		this.make = Make;
		this.model = Model;
	}
	// constructor to make a new car 
	// the user will input the make model and price of the car and it will be stored in the private data fields of the car class
	// like car ca1 = new car("Subaru","Impreza", 20000);
	// this will create a new car object called ca1 and the make will be subaru
	// .this means that the make of the car object caR1 will be subaru and the model will be impreza and the price will be 20000
	 
	 // get price method 
	  double getPrice(){
	  
	  return price;
			  
	}
	  // get make method 
	  String getMake(){
		  
		  return make;
				  
	}
	  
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
		
		System.out.println("Price:"+price);
		// prints out the price of the car object 
		System.out.println("Model:"+model);
		// prints out the model of the car object
		System.out.println("Make:"+make);
		// prints out the make of the car object

	}
}
	
	// print out to console make models and price 
	// start 
	
	static class Dealership
	//creates a new data type called dealership 
	
	{
		private double lotsize;
		
		private double currentlot;
		
		private String Name;

		// creates attrubute essentially saying when we create a new dealership object 
		//this data type will hold the lot size, current lot and name of the dealership
	
	
	public Dealership(double lotsize,double currentlot,String Name)

	// constructor to make a new dealership object
	// the user will input this data 
	// to create a new dealership it will be like this Dealership d1 = new Dealership(lotsize=100, currentlot=50, Name="Georges Dealership");
	
	{
		this.lotsize = lotsize;
		// sets the lotsize of the dealership object to the user input using the this keyword
		this.currentlot = currentlot;
		this.Name = Name;

		// these are essentially say this.name = Name meaning make the name of the dealership object equal = to anything 
		//we can call this in the main method by doing d1.Name = "Georges Dealership" and it will set the name of the dealership object to Georges Dealership
		// it sets the current lot of the dealership object to the user input using the this keyword
		// so dealership.name = "Georges Dealership" will set the name of the dealership object to Georges Dealership
		// so in main method we can do d1.currentlot = 50 and it will set the current lot of the dealership object to 50
	}

	public double getLotsize() {
		return lotsize;
	}

	public double getCurrentlot() {
		return currentlot;
	}

	public String getName() {
		return Name;
	}

	public String setName(String Name) {
		this.Name = Name;
		return Name;
	}

	public double setLotsize(double lotsize) {
		this.lotsize = lotsize;
		return lotsize;
	}

	public double setCurrentlot(double currentlot) {
		this.currentlot = currentlot;
		return currentlot;
	}
}

// end of dealership class

}

//end of main class 




	

	 

	

	  
	
			  
	  
	
	
	

	
