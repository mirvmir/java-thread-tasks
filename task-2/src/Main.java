public class Main {
    public static void main(String[] args) {
        Turn turn = new Turn();

        Thread t1 = new ThreadClass("T1", turn, true);
        Thread t2 = new ThreadClass("T2", turn, false);

        t1.start();
        t2.start();
    }
}
