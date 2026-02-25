package problemsonOops;
class student{
	int age;
	String name ;
	
	void display() {
		System.out.println("hi my name is : "+ name);
		System.out.println("and my age is : "+ age);
	}
}
public class First {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		student s1= new student();
		s1.name = "harthik";
		s1.age = 24;
		s1.display();

	}

}

/*
Problem Statement
Create a class Student with:

attributes: name, age

method: displayDetails()
Create an object and print the details.
*/