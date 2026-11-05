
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
	
	private String make;
	
	// creates attributes of the car make 
	  
	private String model;
	
	// creates an attribute of the car model
	
	public void car(String make,String Model,Double Price);
	
	{ 
		this.price = price;
		this.make = make;
		this.model = model;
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
	  
	  //get model method 
	  String getModel(){
		  
		  return model;
				  
	}
	  
	public void PrintCarDetails() {
		
		System.out.println("Price:"+Car.getPrice);
		System.out.println("Model:"+Car.getModle);
		System.out.println("Make:"+Car.getMake);

	}
	
	static class Dealership
	
	{
		private double lotsize;
		
		private double currentlot;
		
		private String Name;
	
	}
	

	 

	

	  
	
			  
	  
	
	
	
}
