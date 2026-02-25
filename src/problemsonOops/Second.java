package problemsonOops;
class car{
	String brand ;
	int Year ;
	car(int year , String brand){
		this.Year=year;
		this.brand=brand;
	}
		void display() {
			System.out.println("the car is "+ brand + " and year is: "+ Year);
		}
}
public class Second {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		car c= new car(1989,"BMW");
		c.display();
	}

}
