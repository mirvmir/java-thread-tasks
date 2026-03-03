public class Main {

    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();

        ThreadClass t1 = new ThreadClass(counter);
        Thread2Class t2 = new Thread2Class(counter);

        System.out.println(t1.getState()); // NEW

        t2.start();
        Thread.sleep(10);

        t1.start();

        System.out.println(t1.getState()); // RUNNABLE
        Thread.sleep(10);

        System.out.println(t1.getState()); // BLOCKED
        Thread.sleep(1000);

        System.out.println(t1.getState()); // TIMED_WAITING

        Thread.sleep(1000);
        System.out.println(t1.getState()); // WAITING

        t1.join();
        t2.join();

        System.out.println(t1.getState()); // TERMINATED
    }
}
