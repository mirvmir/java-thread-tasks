public class ThreadClass extends Thread {
    private int period;

    public ThreadClass(int period) {
        this.period = period*1000;
    }

    @Override
    public void run() {
        while (!isInterrupted()) {
            System.out.println(java.time.LocalTime.now());

            try {
                Thread.sleep(period);
            } catch (InterruptedException e) {
                interrupt();
                break;
            }
        }
    }
}
