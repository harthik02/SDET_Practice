package problemsonOops;
import java.util.*;
abstract class loans{
	double amount;
	loans(double loan){
		this.amount=loan;
	}
	abstract double calculateInterest();
}
class homeloans extends loans{
	homeloans(double amount){
		super(amount);
	}
	double calculateInterest() {
		return amount*0.08;
	}
}
class carloans extends loans{
	carloans(double amount){
		super(amount);
	}
	double calculateInterest() {
		return amount*0.10;
	}
}
public class Thirteenth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<loans> arr=new ArrayList<>();
		arr.add(new homeloans(40000));
		arr.add(new carloans(70000));
		for( loans lo : arr) {
			System.out.println(lo.calculateInterest());
		}
	}

}
