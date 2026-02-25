package assignments;
class Calculator {
private int count=0;
void calculator(int count){
	this.count=count;}

    int add(int a, int b) {
    	count++;
        return Math.abs(a + b);
        
    }

    int subtract(int a, int b) {
    	count++;
        return Math.abs(a - b);
    }

    int multiply(int a, int b) {
    	count++;
        return Math.abs(a * b);
    }

    int divide(int a, int b) {
    	
        if (b == 0) {
            System.out.println("Err: division by zero");
            return 0;
        }
        count++;
        return Math.abs( a / b);
    }

    int modulus(int a, int b) {
        if (b == 0) {
            System.out.println("Err: division by zero");
            return 0;
        }
        count++;
        return Math.abs(a % b);
    }

    int power(int a, int b) {
        int result = 1;
        for (int i = 0; i < b; i++) {
            result *= a;
        }
        count++;
        return Math.abs(result);
    }

    int calculate(int a, int b, char op) {
        switch (op) {
            case '+':
                return add(a, b);
            case '-':
                return subtract(a, b);
            case '*':
                return multiply(a, b);
            case '/':
                return divide(a, b);
            case '%':
                return modulus(a, b);
            case '^':
                return power(a, b);
            default:
                return 0;
        }
    }
    int getcount() {
    	return count;
    }
}


public class day2_7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calculator cal=new Calculator();
		System.out.println(cal.calculate(-12,-6, '+'));
		System.out.println(cal.calculate(-12,-6, '+'));
		System.out.println(cal.calculate(-12,-6, '+'));
		System.out.println(cal.calculate(-12,-6, '+'));
		System.out.println(cal.calculate(-12,-6, '+'));
		System.out.println(cal.calculate(-12,-6, '+'));
		
		System.out.println(cal.calculate(-12,-6, '+'));
		System.out.println(cal.calculate(-12,-6, '+'));
		System.out.println(cal.getcount());
	}

}
