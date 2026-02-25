package assignments;
import java.util.*;
public class day2_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,2,3,5,63,2};
		List<Integer> list=new ArrayList<>();
		for(int x:arr) {
			list.add(x);
		}
		Collections.sort(list,(a,b)->Integer.bitCount(a)-Integer.bitCount(b));
		for(int x:list) {
			System.out.print(x+" ");
		}
	}

}

/*
An array A of integers is given.
You need to sort the elements of the array by the number of set bits (1s) in their binary representation in ascending order.

Important Note

If two elements have the same number of set bits,
they must appear in the same order as in the original array (stable sorting).

Input Format

First line: integer N

Second line: N integers

Output Format

Print the sorted array
*/