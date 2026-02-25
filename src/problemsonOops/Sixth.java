package problemsonOops;
class Solution{
	int add(int a , int b) {
		return a+b;
	}
	double add(double a,double b) {
		return a+b;
	}
}
public class Sixth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Solution sol=new Solution();
		System.out.println(sol.add(10,20));
		System.out.println(sol.add(10.5,20.2));
	}

}
