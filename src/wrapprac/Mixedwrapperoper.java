package wrapprac;

public class Mixedwrapperoper {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "10";
		String s2= "20.4";
		
		Integer i1= Integer.valueOf(s);
		Double d1= Double.valueOf(s2);
		
		double sum = i1+d1;
		System.out.println(sum);

	}

}
