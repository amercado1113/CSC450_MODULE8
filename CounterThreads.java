// CounterThreads.java
// Demonstrates concurrency with two threads: count up and count down

public class CounterThreads {

    public static void main(String[] args) {
        Thread countUpThread = new Thread(new CountUp());
        Thread countDownThread = new Thread(new CountDown(countUpThread));

        // Start the first thread
        countUpThread.start();
        // Start the second thread
        countDownThread.start();
    }
}

// Thread 1: Counts up to 20
class CountUp implements Runnable {
    @Override
    public void run() {
        try {
            for (int i = 0; i <= 20; i++) {
                System.out.println("Count Up: " + i);
                Thread.sleep(200); // small delay to see output
            }
        } catch (InterruptedException e) {
            System.out.println("CountUp thread interrupted");
        }
    }
}

// Thread 2: Waits for thread 1 to finish, then counts down
class CountDown implements Runnable {
    private Thread dependency;

    public CountDown(Thread dependency) {
        this.dependency = dependency;
    }

    @Override
    public void run() {
        try {
            dependency.join(); // wait until CountUp finishes
            for (int i = 20; i >= 0; i--) {
                System.out.println("Count Down: " + i);
                Thread.sleep(200);
            }
        } catch (InterruptedException e) {
            System.out.println("CountDown thread interrupted");
        }
    }
}

