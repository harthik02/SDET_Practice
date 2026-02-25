package assignments;
import java.util.*;

public class day1_4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		String scam=sc.next();
		String currentword ="";
		String longestword ="";
		for(int i=0;i<scam.length();i++) {
			char ch=scam.charAt(i);
			if(Character.isUpperCase(ch)) {
				if(currentword.length()>longestword.length()) {
					longestword=currentword;
				}
				currentword="";
			}
			currentword+=ch;
		}
		if(currentword.length()>longestword.length()) {
			longestword=currentword;
		}
		System.out.println(longestword);

	}

}
