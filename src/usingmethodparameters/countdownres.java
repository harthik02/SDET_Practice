package usingmethodparameters;

public class countdownres {
static void count( int countdown) {
	if(countdown>0) {
		System.out.println(countdown + " ");
		count(countdown-1);
	}
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		count(10);

	}

}
