package usingusecases;
import java.util.concurrent.locks.ReentrantLock;
class Counter {
    int count = 0;
    ReentrantLock lock = new ReentrantLock();

    void increment() {
        lock.lock();              
        try {
            count++;
        } finally {
            lock.unlock();        
        }
    }
}

class Worker implements Runnable {
    Counter counter;

    Worker(Counter counter) {
        this.counter = counter;
    }

    public void run() {
        for (int i = 0; i < 10000; i++) {
            counter.increment();
        }
    }
}

public class Lockz {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub

        Counter counter = new Counter();

        Thread t1 = new Thread(new Worker(counter));
        Thread t2 = new Thread(new Worker(counter));

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Count: " + counter.count);
	}

}

