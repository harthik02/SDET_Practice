package assignments;
import java.util.*;
public class day2_4 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {-1,-2,-3,1,2,3};
		List<Integer> list=new ArrayList<>();
		for(int x:arr) list.add(x);
		Collections.sort(list,(a,b)-> Math.abs(a)-Math.abs(b));
		for(int x:list) {
			System.out.print(x + " ");
		}
	}

}
