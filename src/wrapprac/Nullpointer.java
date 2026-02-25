package wrapprac;

public class Nullpointer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Integer a = null;
		if(a!=null) {
			int b=a;
			System.out.println(a);
		}else {
			System.out.println("value is null , there is a problem");
		}
	}

}
