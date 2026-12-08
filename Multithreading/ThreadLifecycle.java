public class ThreadLifecycle {

    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(() -> {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        System.out.println("Before start: " + t.getState());
        t.start();
        System.out.println("After start: " + t.getState());
        Thread.sleep(100);
        System.out.println("While sleeping: " + t.getState());
        t.join();
        System.out.println("After finish: " + t.getState());
    }
}
