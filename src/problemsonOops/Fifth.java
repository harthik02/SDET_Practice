package problemsonOops;
class person{
	String name;
	person(String name){
		this.name=name;
	}
}
class Employee extends person{
	double salary;
	Employee(String name,double salary){
		super(name);
		this.salary=salary;
	}
		void displayperson() {
			System.out.println("this is the name of the person: "+ name);
			System.out.println("this is the salary: "+ salary);
	}
}
public class Fifth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee p=new Employee("harthik",20000);
		p.displayperson();
	}

}


/* 
Problem Statement
Create Person class with name
Create Employee class that adds salary and prints both.*/