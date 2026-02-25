package wrapprac;
import java.util.ArrayList;
public class sumofwrapobj {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> num = new ArrayList<>();
		num.add(10);
		num.add(35);
		num.add(54);
		num.add(45);
		num.add(45);
		
		int sum = 0;
		for (int i :num) {
			sum +=i;
		}
		System.out.println(sum);
	}

}


/* 
 * Problem

Create an ArrayList<Integer> and calculate the sum of all elements.

Concept Tested

Auto-unboxing

Wrapper arithmetic
 */