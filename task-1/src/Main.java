public class Main {
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();

        Thread waiter = new Thread(counter::waitHere);
        waiter.start();
        for (int i = 0; i < 200; i++) {
            Thread.State s = waiter.getState();
            if (s == Thread.State.WAITING) {
                break;
            }
            Thread.sleep(1);
        }
        System.out.println(waiter.getState()); // WAITING
        counter.wakeWaiter();

        ThreadClass t1 = new ThreadClass(counter);
        ThreadClass t2 = new ThreadClass(counter);

        System.out.println(t1.getState()); // NEW

        t1.start();
        t2.start();

        System.out.println(t1.getState()); // RUNNABLE

        t2.run();

        System.out.println(t1.getState()); // TIMED_WAITING

        t1.run();

        System.out.println(t1.getState()); // TERMINATED
    }
}
