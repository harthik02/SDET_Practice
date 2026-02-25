package wrapprac;
import java.util.*;
public class Safedivision {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the number one : ");
		String a=sc.next();
		System.out.println("enter the number two : ");
		String b=sc.next();
		
		Integer ais= Integer.valueOf(a);
		Integer bis= Integer.valueOf(b);
		if(ais==0) {
			System.out.println("Invalid input");
		}else if(bis==0) {
			System.out.println("division by zero , change the value of b ");
		}else {
			System.out.println("the division of " + ais + " and " + bis +" is: ");
			System.out.println(ais/bis);
		}
		sc.close();
	}

}
