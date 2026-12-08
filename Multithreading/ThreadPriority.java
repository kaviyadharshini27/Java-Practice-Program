public class ThreadPriority {

    public static void main(String[] args) {
        Thread low = new Thread(() -> System.out.println("Low priority thread"));
        Thread high = new Thread(() -> System.out.println("High priority thread"));
        low.setPriority(Thread.MIN_PRIORITY);
        high.setPriority(Thread.MAX_PRIORITY);
        System.out.println("Priorities: " + low.getPriority() + ", " + high.getPriority());
        low.start();
        high.start(); // priority is only a hint; output order may vary
    }
}
