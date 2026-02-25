package problemsonOops;
import java.util.*;
class pillalu{
	private int id;
	private String name ;
	private double marks;
	pillalu(int id,String name,double marks){
		this.id=id;
		this.name=name;
		this.marks=marks;
	}
public int getid(){return id;}
public String getname() {
	return name;
}
public double getmarks() {
	return marks;
}
}
class StudentService{
	private ArrayList<pillalu> pil=new ArrayList<>();
	void addStudent(pillalu s) {
		pil.add(s);
	}
	void sorted() {
		Collections.sort(pil,(s1,s2) -> Double.compare(s1.getmarks(),s2.getmarks()));
	}
void displayall() {
	for(pillalu s :pil) {
		System.out.println(s.getid()+"|"+s.getname()+"|"+s.getmarks());
	}
	
}
}

public class Studs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 StudentService service = new StudentService();

	        pillalu s1 = new pillalu(1, "Harthik", 85.5);
	        pillalu s2 = new pillalu(2, "Arjun", 90.0);
	        pillalu s3 = new pillalu(3, "Rahul", 78.2);

	        service.addStudent(s1);
	        service.addStudent(s2);
	        service.addStudent(s3);

	        service.sorted();
	        service.displayall();
	}

}

