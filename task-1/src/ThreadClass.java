public class ThreadClass extends Thread {
    private final Counter counter;

    public ThreadClass(Counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        counter.wakeUp();
        counter.inc();
    }
}
