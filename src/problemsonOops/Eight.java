package problemsonOops;
import java.util.*;
interface Payment{
	void creditcard(double amount,double balance);
	void UPIpayment(double amount,double balance);
}
class creditcardpayment implements Payment{
	public void creditcard(double amount,double balance) {
		System.out.println("paid"+ amount + "using creditcard");
		balance-=amount;
		System.out.println("the remaining amount in your account is: "+ balance);
	}
	public void UPIpayment(double amount,double balance) {
	}
}
class UPIpaymentmethod implements Payment{
	public void creditcard(double amount,double balance) {
	}
	public void UPIpayment(double amount,double balance) {
		System.out.println("paid "+amount+"using UPIpayment");
		balance-=amount;
		System.out.println("the remaining amount in your account is: "+ balance);
	}
}
public class Eight{
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		double balance = 20000d;
		double amount = sc.nextDouble();
		Payment pay=new creditcardpayment();
		Payment pay2=new UPIpaymentmethod();
		System.out.println("1.creditcard");
		System.out.println("2.UPI");
		int choice = sc.nextInt();
		switch(choice) {
		case 1:{
			pay.creditcard(amount,balance);
			break;
		}
		case 2:{
			pay2.UPIpayment(amount,balance);
			break;
		}
		
	}
		sc.close();
}
}
