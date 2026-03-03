import java.time.LocalTime;
import java.util.Random;
import java.util.concurrent.BlockingQueue;

class Producer extends Thread {
    private final BlockingQueue<Integer> buffer;
    private final Random random = new Random();

    public Producer(BlockingQueue<Integer> buffer) {
        super("Producer");
        this.buffer = buffer;
    }

    @Override
    public void run() {
        while (!isInterrupted()) {
            int value = random.nextInt(1000);
            try {
                buffer.put(value);
                System.out.println("Сгенерирвано случайное число: " + value);
                Thread.sleep(200);
            } catch (InterruptedException e) {
                interrupt();
                break;
            }
        }
    }
}