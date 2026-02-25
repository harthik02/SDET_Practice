package problemsonOops;
import java.util.*;
class Emp{
	private int id;
	private String name;
	Emp(int id,String name){
		this.id=id;
		this.name = name;
	}
	int getid() {
		return id;
	}
	String getname() {
		return name;
	}
}
public class Fourteenth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Integer,Emp> arrs=new HashMap<>();
		arrs.put(101, new Emp(1,"harthik"));
		arrs.put(102, new Emp(2,"jaswith"));
		int searchid=101;
		Emp e=arrs.get(searchid);
		if(e!=null) {
			System.out.println(e.getid()+" is in "+ e.getname());
		}
	}

}
