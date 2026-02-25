package usingmethodparameters;

public class recwithcon {
static int rec(int start,int end) {
	if (start<0||end<start) {
		return 0;
	}else {
		return end +rec(start,end-1);
	}
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int result= rec(0,-1);
		System.out.println(result);

	}

}
