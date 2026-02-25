package problemsonOops;
import java.util.*;
class InsufficientBalanceException extends Exception{
	public InsufficientBalanceException(String message) {
		super(message);
	}
}
class BkAccounts{
	private double balance=50000;
	void withdraw(double amount) throws InsufficientBalanceException{
		if(amount>balance) {
			throw new InsufficientBalanceException("amount exceeds the balance");
		}
		else {
			balance-=amount;
			System.out.println("remaining balance: "+balance);
		}
	}
}
public class Twelth {

	public static void main(String[] args) throws InsufficientBalanceException {
		// TODO Auto-generated method stub
		BkAccounts bk=new BkAccounts();
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the amount to he be withdrawn: ");
		double withdraww = sc.nextDouble();
		try {
			bk.withdraw(withdraww);
		}catch(InsufficientBalanceException e){
			System.out.println(e.getMessage());
		}
		sc.close();
	}

}

/*
Create a BankAccount.

Method withdraw(amount)

If amount > balance → throw custom exception InsufficientBalanceException
*/