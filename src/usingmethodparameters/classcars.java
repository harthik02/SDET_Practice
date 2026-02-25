package usingmethodparameters;
import java.util.Scanner;
public class classcars {
public void cars(int speed) {
	if(speed > 200) {
		System.out.println("the car is going super fast");
	}else {
		System.out.println("the car isn't going super fast , press the gas dammit");
	}
	
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	     Scanner scanner= new Scanner(System.in);
		System.out.println("enter your car's speed :");
		int speed1 = scanner.nextInt();
		
		  classcars car = new classcars(); // create object
	        car.cars(speed1);
		scanner.close();
		

	}

}
