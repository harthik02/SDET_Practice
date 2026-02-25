package problemsonOops;
import java.util.*;
class studentz{
	private int id;
	private String name;
	private double marks;
	studentz(int id,String name,double marks){
		this.id=id;
		this.name=name;
		this.marks=marks;
	}
public int getid() {
	return id;
}
public String getname() {
	return name;
}
public double getmarks() {
	return marks ;
}
}
public class Fifteen {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<studentz> stu= new ArrayList<>();
		stu.add(new studentz(8,"harthik",89));
		stu.add(new studentz(11,"hahik",79));
		stu.add(new studentz(9,"rakshith",80));
		stu.add(new studentz(10,"krish",65));
		
		Collections.sort(stu,(s1,s2)-> Integer.compare(s2.getid(),s1.getid()));
		System.out.println("sorted in descending order: ");
		for(studentz s:stu) {
			System.out.println(s.getid()+" "+s.getname()+" "+s.getmarks());
		}
	}

}
