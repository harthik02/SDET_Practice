package usingmethodparameters;

public class methodoverloading {
static double plusmethod(double d,double e) {
	return d+e;
}
static int plusmethod(int x,int y) {
	return x+y;
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int mynum1=plusmethod(5,6);
		double mynum2=plusmethod(8.0,6.6);
		System.out.println(mynum1);
		System.out.println(mynum2);
	

	}

}
