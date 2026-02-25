package problemsonOops;
abstract class shape{
	abstract double area();
	abstract double perimeter();
}
class rectangle extends shape {
	double length,width ;
	rectangle(double l , double w){
		length =l;
		width=w;
	}
	double area() {
		return length*width;
	}
	double perimeter() {
		double peri=(length+width)*2;
		return peri;
	}
}
public class Seventh {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		shape sh = new rectangle(10,20);
		System.out.println("area: "+sh.area());
		System.out.println("perimeter: "+sh.perimeter());
	}

}

/*
Create an abstract class Shape with method area()
Implement it in Rectangle.
*/