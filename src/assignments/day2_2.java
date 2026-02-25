package assignments;
import java.util.*;
public class day2_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {12,34,54,75,47,45};
		List<Integer> list= new ArrayList<>();
		for(int x:arr) {
			list.add(x);
		}
		Collections.sort(list,(a,b)->a%10-b%10);
		for(int x:arr) {
			System.out.print(x+" ");
		}
	}

}
