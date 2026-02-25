package problemsonOops;
interface notification{
	void send(String message) ;
		
	}
class EmailNotification implements notification{
	public void send(String message) {
		System.out.println("email sent: "+ message);
	}
}
class SMSNotification implements notification{
	public void send(String message) {
		System.out.println("email sent: "+ message);
	}
}
public class Tenth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		notification[] notifications= {
				new EmailNotification(),
				new SMSNotification()	
		};
		for(notification n :notifications) {
			n.send("your order is confirmed");
		}
	}

}

/*
Design a Notification System.

Create an interface Notification with method:

void send(String message);


Implement two classes:

EmailNotification

SMSNotification

In main(), store both objects in a single array and send notifications using a loop.

🧠 Rules

Use interface reference

Use runtime polymorphism

Do NOT use if-else to check object type

*/