package wrapprac;
import java.util.*;
public class RemoveINTcache {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("how many no  of inputs you wanna put : ");
		int n=sc.nextInt();
		ArrayList<Integer> finalis=new ArrayList<>();
		for(int i =0;i<n;i++) {
			Integer val = sc.nextInt();
			if(val <= -128||val>127) {
				finalis.add(val);
			}
			}
		System.out.println(finalis);
	}

}
