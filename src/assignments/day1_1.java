package assignments;

public class day1_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "hey_there_my_name_is_harthik";
		for(int i=0;i<s.length();i++) {
		char ch = s.charAt(i);
			if(ch != '_') {
			System.out.print(ch);
		}else {
			System.out.println();
		}
	}

}
}
