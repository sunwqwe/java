package thread;

public class ThreadDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread thread = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("子线程执行：" + i);
            }
        });

        thread.start();

        for (int i = 1; i <= 3; i++) {
            System.out.println("主线程执行：" + i);
        }

        thread.join();
        System.out.println("子线程执行结束，主线程继续执行");
    }
}
