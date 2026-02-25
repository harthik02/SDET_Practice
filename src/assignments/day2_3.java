package assignments;
import java.util.*;
public class day2_3 {
	static int DigitCount(int n) {
		int count=0;
		while(n>0) {
			count++;
			n/=10;
		}
		return count;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr={12,11,111,123,4,23};
		List<Integer> list=new ArrayList<>();
		for(int x:arr) list.add(x);
		Collections.sort(list,(a,b)-> DigitCount(b)-DigitCount(a));
		for(int x :list) {
			System.out.print(x+" ");
		}
	}

}
