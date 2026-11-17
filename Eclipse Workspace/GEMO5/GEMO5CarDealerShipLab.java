
import java.util.Scanner;

// import java scanner class 
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
//imports all needed to read and write from a file 


public class GEMO5CarDealerShipLab
{

	
	public static void main(String[] args)
	{
		
		//File outputFile = new File("cars_output.txt");
		
		//construct a reference to a file called cars output.txt
		
		//String absoluteFilePath = gradeFile.getAbsolutePath(); 
		
		// this will be equal to the file path located on the computer where the txt file will be 
	

		Scanner KeyboardInput = new Scanner(System.in); 

		// Initialize scanner 

		System.out.println("***************************************");
		System.out.println("** WELCOME TO THE CAR DEALER PROGRAM **");
		System.out.println("***************************************");
		// formatting to start the car dealer ship program
		// create the array for the dealer ships set to 1 hard coded
		
		Car [] allcars= new Car[3];
		// create the car array to store hard coded  cars 
		
		allcars[0] = new Car("Toyota", "Tacoma", 35000);
		allcars[1]=new Car("Subaru", "Crosstrek", 30000);
		allcars [2] = new Car("Honda", "civic", 25000);
		// adds all these into to array 
		

		Dealership Dealership1 = AddDealer(KeyboardInput);
		
        
		// uses the add car method to add a car to the dealer ships data type in the array 
		

        System.out.println("----------------- DEALERSHIP DETAILS ----------------- ");
        Dealership1.printDealershipDetails();

        System.out.println("----------------- ALL CAR INVENTORY ----------------- ");
        Dealership1.displayAllCars(allcars);
		// displays all of the inventory in dealer ship in array position 0 
        // starts the most expensive car 
		System.out.println("----------------- MOST EXPENSIVE CAR INVENTORY ----------------- ");
		Car mostExpensive = Dealership1.getMostExpensiveCar(allcars);	
		
		mostExpensive.PrintCarDetails();
		// gets the most expensive car from dealer ship in position array [0]
		
	}

	// end of main class

	public static Dealership AddDealer(Scanner KeyboardInput)
	// only need to pass the keyboard input to this method because we use = keyboard input.nextline
	{

	System.out.print("Dealership Name: ");
	//prompts user for Car 
	String Name = KeyboardInput.nextLine();
	// sets name to keyboard input from the user 


	System.out.print("Whats the Maximum Lot Size: ");
	double MaxLot = KeyboardInput.nextDouble();


    Dealership dealership = new Dealership(MaxLot, 0, Name);

	return dealership;

	}

	// creates a new dealer ship that 
	// assigns the values from the user above into the dealer ship

}

	// these are methods that will need to called into main to get the input from the user
	// we can't put these any where  else like inside a class cause then main can't reach them off the heap

	// start of the car class 
	class Car
	 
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
	// get.make and get.model are methods that will be used to access the make and model of the car from the car class that if called from main would return the value back to the main
	
	public Car(String make,String model,double price)
	// constructor to make a new car
	
	{ 
		this.price = price;
		this.make = make;
		this.model = model;
	}
	// constructor to make a new car 
	// if we want to make a new car we will need to use the constructor to make a new car
	// for example if we want to make a new car we will need to use this constructor
	// to make a new car we will use the constructor car(String make,String Model,Double Price);
	// this will create a new car with the make, model and price that we specify when we call the constructor
	// think of the car data type as a blank it start with blank model make price
	// we need this instead of making a blank car and setting make, model and price one by one,
	// because the constructor fills them all in at once so every car starts complete.
	// this.model essentially say in this instance of a car set each field  like make model an dprice to the valuve that was pass in 
	// example: new Car("Toyota", "Camry", 25000) means this.model = "Camry" for that car
	// so if we say this.printcardetails this would print out all the car details to the console
	// it assumes that the car we just created is .this car 

	 // get price method 
	  double getPrice(){
	  
	  return price;
	  // returns the price of the car to the main method when called
	  // for example if we want to get the price of the car we will need to use the getPrice method to access it from the car class
	  // double getPrice() is a method that will be used to access the price of the car from the car class
	  //in code this will look like this d5ouble price = Car.getPrice();
	  // this will get the price of the car from the car class and store it in the variable price in the main method
	  // we can then use the variable price that is stored back into the main
	  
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

	  
	public void PrintCarDetails() {
		
		
	System.out.println(getMake() + " " + getModel() + " $" + getPrice());
	// prints out the make by using .getmake to get the make
	// then using the get model to get the model 
	// then by using get price to get the price
	// this prints out each car once this is then put into a for loop 
	// that iterates through the array using this method to print out each car
	// so essentially this is a helper method that helps another method get the data
	// it needs to print out all of the car because this just prints out one 
	// leads to displayAll car method to print out 
		
	}

}

	// end of the car class
	
	// start the dealer class
	
	class Dealership

	{
	
		private double lotsize;
		
		private double currentlot;
		
		private String Name;

		private Car[] cars;

		// creates attributes of the dealer class
		// every dealer will have a lot size, current lot and name and array thats full of cars 
		// make it private so that it can only be accessed by the dealer class
		// to get the lot size, current lot and name of the dealer we will need to use a get method to access it from the dealer class
		// in the end we will have an array of dealer ships that contain the lot size name current lot and an array of cars thats with that specific dealer ship 
		

	public  Dealership(double lotsize,double currentlot,String Name)
	
	{
		this.lotsize = lotsize;
		this.currentlot = currentlot;
		this.Name = Name;
		this.cars = new Car[(int) lotsize];	}

	// constructor to make a new dealer ship
	// if we want to make a new dealer ship we will need to use the constructor to make a new dealer ship
	// for example if we want to make a new dealer ship we will need to use the constructor
	// to make a new dealer ship we will use the constructor Dealer ship(double lotsize,double currentlot,String Name);
	//this will create a new dealer ship with the lotsize, currentlot and name that we specify when we call the constructor
	// new Car[lotsize] builds a new array that can hold  cars that and has a length of the max lot size that it can hold 
	// this. means "this dealership's own cars", so every dealership gets its own array
	// Without “this.”, Java would just set the parameter equal to itself, and the dealerlot would stay 0.
	// because the feild are private in the dealership class
	
	
	public double getLotsize(){
		
		return lotsize;
	}
	// end of the get lotsize method
	// if we want to get the lotsize of the dealer ship we will need to use the
	// car1.getLotsize() method to access it from the dealer ship class
	// then store it into the main method 

	public double getcurrentlot(){
		
		return currentlot;
	}
	// this will get the current lot and return it to the main method 
	// if we code car1().getcurrentlot 
	// it will return it to the main method 
	// end of the get lot size method 

	public String getDealerName(){

		return Name;

	}
	
	public void AddCar(Car newCar) {
				
		if(currentlot < lotsize) {
						
			currentlot++;
			// update the current lot variable to use for the if statement
			// if allowed to add car update the current lot 
            System.out.println("Success! car Added the dealership ");
            
            // print out car added
            
            System.out.println("Updated current lot count: " +currentlot);
            
            // update the lot count to further compare 
        } 
		
		else {
        	
        	System.out.println("error the lot is full! YOU CANNOT ADD NEW CARS");
        	
        	//print out error if lot size is smaller than current cars 
			
		}

		//  HOW TO USE THIS METHOD IN main:
		// 1. make a car:       Car myCar = new Car("Honda", "Civic", 25000);
		// 2. pick a dealer ship: allDealerships[1] (Tom's Dealer)
		// 3. call the method:   allDealerships[1].AddCar(myCar);
		// The dealer ship checks its lot size and updates its count if there is room.
		
		// HOW ITS USED IN MAIN 
	    // allDealerships[1].AddCar(allcars[0]);
		// this adds a car to dealership in Alldealers array position 1 which is toms dealer 
	    // - allDealerships[1] picks Tom's Dealer from the array
	    // - .AddCar(******) calls this method on that dealer ship
	    // - allcars[0] (the Toyota Tacoma) is passed into the method as newCar
	    // Each call that succeeds raises current lot by 1, so calling it
	    // again with allcars[1] would add the Subaru as well.
		// we need this for the main method to create a new car 
		

	}

	public Car getMostExpensiveCar (Car[]allcars){

	Car MostExpensive = allcars[0];

	// we assume that the first car in the all cars array is the most expensive 
	//its more than likely not but to create a variable we have to assign it a value and to start 
	// we can assign it to the first car within the length 

	for (int i = 0; i < allcars.length; i++ )
	{
		// creates a for loop to go through each iteration of the cars in the array
		// uses a .length to get the total length of the array to get the value of the for loop to compare

		// start if to compare prices

		if (allcars[i].getPrice() > MostExpensive.getPrice())

			// if the current car in the array given the position of i is greater  than  the current 
			// its true meaning is becomes the most expensive 
			// we use the .getprice method to return the value of the price within the car  in the index position

		{

			 MostExpensive = allcars[i];

			// this sets the if statement to if it greater than the current it  is the new most expensive car
			// the for loop goes through the whole array


					}
		}
	
	return MostExpensive;

	
	}

	// end of the get dealer name method 

	// method to display all cars and there details 

	public void displayAllCars(Car allcars[]){

    for (int i = 0; i < allcars.length; i++) 
    // start the for loop to iterate through all the cars on the lot 
	// we know how long this will be because we have the current lot which is how many cars we have 
	
        allcars[i].PrintCarDetails();
        // cars[i] is the cars in the array we start at 0 and go through the array until to current lot 
        // PrintCarDetails() is your method in the Car class that prints price, model and make
		// thats in the car class so we are able to pull into the method to print out each car and make model price 
    	// we call 
    
	}

	
	public void printDealershipDetails(){

		System.out.println("the dealership can hold: "+lotsize+" cars");
		System.out.println("the dealership is currently holding: "+currentlot+" cars");
		System.out.println("Dealership Name: "+Name);
	}
	// end of the print car details method 
	// when the method is called it will print out the dealer details 
	//
	}


		
	

	
	




