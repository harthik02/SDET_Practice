package assignments;
import java.util.*;
public class day1_3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String scan=sc.next();
		for(int i=0;i<scan.length();i++) {
			char ch = scan.charAt(i);
			if(Character.isUpperCase(ch)) {
				System.out.print(" "+ch);
			}else {
				System.out.print(ch);
			}
		}
		sc.close();
		}

}


/*
Problem Statement
Convert a CamelCase string into a space-separated sentence.

Input

thisIsCamelCase


Output

this Is Camel Case

*/