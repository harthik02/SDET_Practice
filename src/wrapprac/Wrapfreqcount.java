package wrapprac;
import java.util.*;
public class Wrapfreqcount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the length of the array you wanna put ");
		int len = sc.nextInt();
		TreeMap<Integer,Integer> counts= new TreeMap<>();
		for(int i=0;i<len;i++) {
			Integer num = sc.nextInt();
			counts.put(num, counts.getOrDefault(num,0)+1);
		}
		for(Integer i : counts.keySet()) {
			System.out.println(i + "has repeated for "+ counts.get(i) + "times");
		}
		sc.close();
	}

}


/*
Given an array of integers, store them as wrapper objects and print the frequency of each element in ascending order.

Input Format
N
arr[0] arr[1] ... arr[n-1]

Output Format
value frequency

Sample Input
7
5 3 5 2 3 5 2

Sample Output
2 2
3 2
5 3
*/