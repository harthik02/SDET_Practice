package problemsonOops;
class CPU{
	void process() {
		System.out.println("the cpu is processing");
	}
}
class computer{
	private CPU cpu;
	computer(){
		cpu = new CPU();
	}
	void start() {
		cpu.process();
	}
}
public class Eleventh {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		computer com=new computer();
		com.start();
	}

}

/*
🧩 Problem Statement

Design a Computer system.

Computer HAS-A CPU

CPU has method process()

Computer calls CPU’s method

⚠️ Do NOT use inheritance
*/