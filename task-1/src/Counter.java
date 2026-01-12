public class Counter {
    private int value = 0;
    private boolean allowWait = true;

    public synchronized void inc() {
        value++;
        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized void waitHere() {
        while (allowWait) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    public synchronized void wakeWaiter() {
        allowWait = false;
        notifyAll();
    }
}