package usingmethodparameters;
import java.util.Scanner;
public class doublegame {
static int doublekeys(int x) {
	 x *=2;
	return x;
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int keys=sc.nextInt();
		for(int i=1;i<keys;i++) {
			System.out.println("double of "+i+" is "+doublekeys(i));
			sc.close();
		}
		

	}

}
