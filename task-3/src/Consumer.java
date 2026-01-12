import java.util.concurrent.BlockingQueue;

class Consumer extends Thread {
    private final BlockingQueue<Integer> buffer;

    public Consumer(BlockingQueue<Integer> buffer) {
        super("Consumer");
        this.buffer = buffer;
    }

    @Override
    public void run() {
        while (!isInterrupted()) {
            try {
                int value = buffer.take();
                System.out.println("Потреблено число: " + value);
                Thread.sleep(500);
            } catch (InterruptedException e) {
                interrupt();
                break;
            }
        }
    }
}