package concsoprac;
public class problem1{
	int y;
	String name;
	problem1(int x,String n){
		y=x;
		name=n;
	}
	 void display() {
		System.out.println(y+" "+ name);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		problem1 myobj=new problem1(11,"harthk");
		myobj.display();}
	}
