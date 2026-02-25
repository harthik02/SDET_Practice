package assignments;
import java.util.*;
public class day1_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int count =0;
		Scanner sc= new Scanner(System.in);
		String check= sc.next();
		for(int i=0;i<check.length();i++) {
			char ch= check.charAt(i);
			if(Character.isUpperCase(ch)) {
				count +=1;
			}
		}
		System.out.println(count);
		sc.close();
	}

}
/*
Problem Statement
Given a CamelCase string S, count the number of words in it.

Input

saveChangesInTheEditor


Output

5

*/
