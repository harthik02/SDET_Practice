package usingmethodparameters;

public class recursion {
static int sum(int x) {
	if (x>0)
	{	return x+sum(x-1);}
	else {
		return 0;
	}
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int y=sum(5);
		System.out.println(y);

	}

}
