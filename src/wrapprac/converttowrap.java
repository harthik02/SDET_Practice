/* convert primitve to wrapper objects 
 * take an int primitive , convert into a wrapper obj , convert it back 
 * print both the values 
 */


package wrapprac;

public class converttowrap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 50;
		Integer obj = Integer.valueOf(a);
		int b = obj.intValue();
		
		System.out.println("primitive type: "+a);
		System.out.println("converted to object: "+ obj);
		System.out.println("converted back to primitive: "+b);
	}

}
