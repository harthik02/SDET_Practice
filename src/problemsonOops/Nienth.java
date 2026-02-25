package problemsonOops;
abstract class loan{
	double amount;
	loan(double loan){
		this.amount=loan;
	}
	abstract double calculateInterest();
}
class homeloan extends loan{
	homeloan(double amount){
		super(amount);
	}
	double calculateInterest() {
		return amount*0.08;
	}
}
class carloan extends loan{
	carloan(double amount){
		super(amount);
	}
	double calculateInterest() {
		return amount*0.10;
	}
}
public class Nienth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		loan l1=new homeloan(50000);
		loan l2=new carloan(70000);
		System.out.println(l1.calculateInterest());
		System.out.println(l2.calculateInterest());

	}
	}



/*
 * Design a Loan System:

Loan (abstract)

HomeLoan, CarLoan

method calculateInterest()
 */