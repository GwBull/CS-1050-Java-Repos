
public class AnimalLabMethods
{

	public static void main(String[] args)
	{

		
		System.out.println("Hello ");
		
		int weight = 10;
		
		
		System.out.println("the dogs weight class is:"+ dogweight(weight));
		
	}
		
		public static String dogweight(int weight)
		
		{
			 
			
			String weightClass = "0";
		
	
			if  (weight > 0 && weight <= 20) {
				
	            weightClass = "Small dog";
	        } else if (weight > 20 && weight < 50) {
	        	
	        	
	            weightClass = "Medium dog";
	            
	        } else if (weight >= 50 && weight <= 100) {
	        	
	            weightClass = "Large dog";
	            
	        } else if (weight > 100) {
	        	
	            weightClass = "Extra Large dog";
	            
	        } else {
	        	
	            weightClass = "Invalid weight";
	            
	            
	        }
			
		      return weightClass;

	        }
		public static int weeklyfood(int dailyfood);
		
		{
			int weeklyfood = dailyfood*7;
			
			return weeklyfood;
		}
		
	}


