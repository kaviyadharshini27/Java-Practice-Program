public class MultipleThreads {

    public static void main(String[] args) {
        for (int i = 1; i <= 3; i++) {
            Thread t = new Thread(() ->
                    System.out.println(Thread.currentThread().getName() + " is running"), "Worker-" + i);
            t.start();
        }
    }
}
