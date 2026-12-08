public class ThreadUsingRunnable {

    public static void main(String[] args) {
        Runnable task = () -> System.out.println("Runnable thread is running");
        new Thread(task).start();
    }
}
