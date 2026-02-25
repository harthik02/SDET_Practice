package clasobj;

public class modifyobj {
	int x=5;
// if we declare an object like this to 5 it can be changed , and it can't be changed when it is declared as final 
	// ex : final int x=5;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		modifyobj obj=new modifyobj();
		obj.x = 50;
		System.out.println(obj.x);
		
		

	}

}
