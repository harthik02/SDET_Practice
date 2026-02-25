package assignments;
import java.util.*;
public class day2_6 {
static int Factors(int n) {
	int count =0;
	for(int i =1;i<n;i++) {
		if(n%i==0) {
			count++;
		}
	}
	return count;
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {12,14,13,3,5,8,7};
		List<Integer> list=new ArrayList<>();
		for(int x:arr) {
			list.add(x);
		}
		Collections.sort(list,(a,b)-> Factors(b)-Factors(a));
		for(int x: list) {
			System.out.print(x+ " ");
		}
	}

}
