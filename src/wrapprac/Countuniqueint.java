package wrapprac;
import java.util.*;
public class Countuniqueint {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the no. of integers: ");
		int n = sc.nextInt();
		
		HashSet<Integer> unique = new HashSet<>();
		for(int  i=0;i<n;i++) {
			String s = sc.next();
			Integer num = Integer.valueOf(s);
			unique.add(num);
			
		}
		System.out.println(unique.size());
		System.out.println(unique);
		sc.close();
	}

}
