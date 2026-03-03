public class Counter {
    private int value = 0;

    public synchronized void inc() {
        value++;
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        try {
            wait();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized void wakeUp() {
        notifyAll();
    }
}