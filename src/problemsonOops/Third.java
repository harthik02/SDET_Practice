package problemsonOops;
class Bankaccount{
	private int balance ;
	void deposit(double amount){
		balance+=amount;
	}
	double getbalance() {
		return balance;
	}
}
public class Third {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bankaccount b= new Bankaccount();
		b.deposit(2000);
		System.out.println("the current balance is "+ b.getbalance());

	}

}
