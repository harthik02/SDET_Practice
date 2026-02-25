package usingmethodparameters;

public class constructorpar {
		int modelyear;
		String modelname;
		// creating a constructor class for the main class 
	public constructorpar(int year,String model){
		modelyear = year; 
		modelname = model;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		constructorpar mycar= new constructorpar(1969,"ford"); //creating an object for the main class which calls the constructor class 
		System.out.println("my car manufactured in the year of : "+ mycar.modelyear);
		System.out.println("And the company of the car is : "+ mycar.modelname);

	}

}
