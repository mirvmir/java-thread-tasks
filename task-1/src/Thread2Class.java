public class Thread2Class extends Thread {
    private final Counter counter;

    public Thread2Class(Counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        counter.inc();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        counter.wakeUp();
    }
}
