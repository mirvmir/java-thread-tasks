public class ThreadClass extends Thread {
    private final Turn turn;
    private final boolean isFirst;

    public ThreadClass(String name, Turn turn, boolean isFirst) {
        super(name);
        this.turn = turn;
        this.isFirst = isFirst;
    }

    @Override
    public void run() {
        for (int i = 0; i < 3; i++) {
            synchronized (turn) {
                while (turn.firstTurn != isFirst) {
                    try {
                        turn.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }

                System.out.println(Thread.currentThread().getName());

                turn.firstTurn = !turn.firstTurn;
                turn.notifyAll();
            }
        }
    }
}
