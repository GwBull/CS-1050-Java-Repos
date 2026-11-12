
import java.util.Scanner;

public class GEMO5CarDealerShipLab
{

	public static void main(String[] args)
	{
		Scanner KeyboardInput = new Scanner(System.in); 

		// Initialize scanner 

		System.out.println("************************************");
		System.out.println("* WELCOME TO THE CAR DEALER PROGRAM*");
		System.out.println("************************************");
		// formatting to start the car dealership program
		Dealership[] allDealerships = new Dealership [1];
		// create the array for the dealerships set to 1 hardcoded
		
        allDealerships[0] = Dealership AddDealer(KeyboardInput);
		// adds a dealership to position 0 in the all dealerships array 
        
        AddCar(KeyboardInput, allDealerships[0]);
		// uses the add car method to add a car to the dealerships data type in the array 

        System.out.println("******** ALL CAR INVENTORY ********");
        allDealerships[0].displayAllCars();
		// displays all of the inventory in dealership in array position 0 
		System.out.println("******** MOST EXPENSIVE CAR  ********");
		// starts the most epxensive car 
		Car mostExpensive = allDealerships[0].getMostExpensiveCar();
		// gets the most expesnive car from dealership in position array [0]
		
		
	}


	// end of main class

	public static Dealership AddDealer(Scanner KeyboardInput)
	// onlt need to pass the keyboard input to this method becasue we use = keyboard input.nextline
	{

	System.out.print("Dealership Name: ");
	//prompts user for Car 
	String Name = KeyboardInput.nextLine();
	// sets make to keyboard input 

	System.out.print("Whats the Maximum Lot Size: ");
	String MaxLot = KeyboardInput.nextLine();

	System.out.print("Whats the current Lot Size: ");
	String CurrentLot = KeyboardInput.nextLine();


	Dealership dealership = new Dealership(Name, MaxLot, CurrentLot);

	return Dealership;

	}

	// creates a new dealer ship that 
	// assigns the values from the user above into the dealership

	

	public static Void AddCar(KeyboardInput)
	// onlt need to pass the keyboard input to this method becasue we use = keyboard input.nextline
	{
	for (int i = 0; i>CurrentCars;i++);{
	// creates a for loop to ask cars and thier data based on the current cars gotten from the dealership prompt
	System.out.print("Make: ");
	//prompts user for Car 
	String make = KeyboardInput.nextLine();
	// sets make to keyboard input 

	System.out.print("Model: ");
	String model = KeyboardInput.nextLine();

	System.out.print("Price: ");
	double price = KeyboardInput.nextLine();

	// asks user for the make model and price

	Car Cars = new Car(make, model, price);
// calls the Car constructor with the three values the user typed
// the order must match the constructor (make, model, price)
// the new car is stored in the variable myCar
// that will then 
	myDealership.AddCar(myCar);
	//check if there is room within the lot before adding


	}
	



	// these are methods that will need to called into main to get the input from the user
	// we cant put these anywehre else like inside a class cause then main cant reach them off the heap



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
	// get.make and get.model are methods that will be used to access the make and model of the car from the car class
	
	public Car(String make,String model,double price)
	// constructor to make a new car
	
	{ 
		this.price = price;
		this.make = make;
		this.model = model;
	}
	// constructor to make a new car 
	// if we want to make a new car we will need to use the constructor to make a new car
	// for example if we want to make a new car we will need to use the constructor
	// to make a new car we will use the constructor car(String make,String Model,Double Price);
	//this will create a new car with the make, model and price that we specify when we call the constructor
	// to make a new car if we put in the main method car("Toyota","Tacoma",30000); this will create a new car with the make Toyota, model Tacoma and price 30000
	 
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
		
		System.out.println("Price:"+this.getPrice());
		System.out.println("Model:"+this.getModel());
		System.out.println("Make:"+this.getMake());

	}

	
	// end the for loop 
	

	//  end of the most expesnive car method 
	

	// end of the car class
	// this is a print method that will print out the details of the car to the console
	// if we want to print out the details of the car we will need to use the PrintCarDetails method to access it from the car class
	// for example printCarDetails() is a method that will 
	
	// print out to console make models and price 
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
		// in the end we will have an array of dealerships that contain the lot size name current lot and an array of cars thats with that specific dealership 
		

	public  Dealership(double lotsize,double currentlot,String Name)
	
	{
		this.lotsize = lotsize;
		this.currentlot = currentlot;
		this.Name = Name;
		this.Car = new car[Lotsize]
	}

	// constructor to make a new dealer ship
	// if we want to make a new dealer ship we will need to use the constructor to make a new dealer ship
	// for example if we want to make a new dealer ship we will need to use the constructor
	// to make a new dealer ship we will use the constructor Dealer ship(double lotsize,double currentlot,String Name);
	//this will create a new dealer ship with the lotsize, currentlot and name that we specify when we call the constructor
	// new Car[lotsize] builds a new array that can hold  cars that and has a length of the max lot size that it can hold 
	// this. means "this dealership's own cars", so every dealership gets its own array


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
		// 2. pick a dealership: allDealerships[1] (Tom's Dealer)
		// 3. call the method:   allDealerships[1].AddCar(myCar);
		// The dealership checks its lot size and updates its count if there is room.
		
		// HOW ITS USED IN MAIN 
	    // allDealerships[1].AddCar(allcars[0]);
		// this adds a car to dealership in Alldealers array position 1 which is toms dealer 
	    // - allDealerships[1] picks Tom's Dealer from the array
	    // - .AddCar(******) calls this method on that dealership
	    // - allcars[0] (the Toyota Tacoma) is passed into the method as newCar
	    // Each call that succeeds raises currentlot by 1, so calling it
	    // again with allcars[1] would add the Subaru as well.
		// we need this for the main method to create a new car 
		

	}

	public Car getMostExpensiveCar (Car[]AllCars)

	Car MostExpensive = AllCars[0];

	// we assume that the first car in the all cars array is the most expesnive 
	//its more than likley not but to create a variable we have to assign it a value and to start 
	// we can assign it to the first car within the length 

	for (int i = 0; i < AllCars.length; i++ )
	{
		// creates a for loop to go through each iteration of the cars in the arrary
		// uses a .length to get the total length of the array to get the value of the for loop to compare

		// start if to compare prices

		if (AllCars[i].getPrice() > MostExpensive.getPrice())

			// if the current car in the array gioven the postion of i is greaster  than  the current 
			// its true meaning is becomes the most expensive 
			// we use the .getprice method to rerunt the value of the pricve wihtin the car  in the index position

		{

			MostExpensive = AllCars[i];

			// this sets the if ststament to if it greater than the current it  is the new most expensive car
			// the for loop goes through the whole array

			System.out.println("The Most expensive Car on the lot is: "+MostExpensive);

		}

	}
	// end of the get dealer name method 

	// method to display all cars and there details 

	public void displayAllCars() {

    for (int i = 0; i < currentlot; i++) {
    // start the for loop to iterate through all the cars on the lot 
	// we know how long this will be because we have the current lot which is how many cars we have 
	{
        cars[i].PrintCarDetails();
        // cars[i] is the cars in the array we start at 0 and go through the array untile to current lot 
        // PrintCarDetails() is your method in the Car class that prints price, model and make
		// thats in the car class so we are able to pull into the method to print out each car and make model price 
    }
	}
	}

	public void printDealershipDetails(){

		System.out.println("the dealership can hold "+lotsize+" cars");
		System.out.println("the dealership is holding "+currentlot+"cars");
		System.out.println("the dealerships is: "+Name);
	}
	// end of the print car details method 
	// when the method is called it will print out the dealer details 
	//
	
	}
	}




