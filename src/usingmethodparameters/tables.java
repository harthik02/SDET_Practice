package usingmethodparameters;

public class tables {
static void table(int x) {
	if (x > 0) {
		for(int i=0;i<=10;i++) {
		     System.out.println(x+"*"+i+"="+(x*i));
		}
	}else {
		System.out.println("not possible");
	}
	
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		table(2);

	}

}
