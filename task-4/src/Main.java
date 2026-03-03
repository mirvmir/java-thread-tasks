public class Main {
    public static void main(String[] args) throws InterruptedException {
        ThreadClass t = new ThreadClass(2);
        t.start();
        Thread.sleep(10000);
        t.interrupt();
    }
}