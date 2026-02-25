package problemsonOops;
class animal{
	void sound() {
		System.out.println("this is the parent sound");
	}
	
}
class dog extends animal{
	void sound() {
		System.out.println("the dog is barking , silence that shyt bruh ");
	}
}
public class Fourth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		animal an= new dog();
		an.sound();
	}

}

/*
Problem Statement
Create a base class Animal with method sound()
Create child class Dog that overrides sound(). */