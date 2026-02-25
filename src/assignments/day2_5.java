package assignments;
import java.util.*;
public class day2_5 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {12,2,3,13,15,14,20};
		List<Integer> list=new ArrayList<>();
		for(int x: arr) list.add(x);
		Collections.sort(list,(a,b)-> (a%2)-(b%2));
		for(int x: list) {
			System.out.print(x+" ");
		}
	}

}
