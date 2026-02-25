package assignments;
import java.util.*;
public class day1_5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String skim=sc.next();
		int count1=0,count2=0;
			for(int i=1;i<skim.length();i++) {
				char ch=skim.charAt(i);
				
				if(Character.isLetterOrDigit(ch) && ch!='_')
				{
					count1++;
				}
				else if(i>0 &&Character.isUpperCase(skim.charAt(ch)) && Character.isUpperCase(skim.charAt(i-1))) 
				{
					count2++;
					
				}
				}
		
		if(count1>=1||count2>1||Character.isUpperCase(skim.charAt(0))) {
			System.out.println("InvaLid");
		
		}
		else {
			System.out.println("VALID");
		}
		
		
	}

}
