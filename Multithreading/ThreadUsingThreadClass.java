public class ThreadUsingThreadClass {

    static class MyThread extends Thread {
        @Override
        public void run() {
            System.out.println("Thread is running");
        }
    }

    public static void main(String[] args) {
        new MyThread().start();
    }
}
