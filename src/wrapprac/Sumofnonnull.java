package wrapprac;
import java.util.*;
public class Sumofnonnull {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the no.of inputs");
		int take = sc.nextInt();
		int sum =0;
		ArrayList<Integer> arr= new ArrayList<>();
		for(int i=0;i<take;i++) {
			String s = sc.next();
			if(!s.equals(null)) {
			    Integer value = Integer.valueOf(s);
			    sum +=value;
			}
		}System.out.println(sum);
		sc.close();
	}

}
