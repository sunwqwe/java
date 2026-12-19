
package thread;

public class ThreadStartDemo {

    public static void main(String[] args) {

        // 第一种：直接调用 run()
        Thread thread1 = new Thread(() -> {
            System.out.println(
                    "当前执行线程：" + Thread.currentThread().getName()
            );
        }, "工作线程1");

        System.out.println("===== 直接调用 run() =====");
        thread1.run();

        // 第二种：调用 start()
        Thread thread2 = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println(
                        "子线程执行：" + i + "，线程名称：" +
                                Thread.currentThread().getName()
                );
            }
        }, "工作线程2");

        System.out.println("===== 调用 start() =====");
        thread2.start();

        // 主线程继续执行
        for (int i = 1; i <= 5; i++) {
            System.out.println(
                    "主线程执行：" + i + "，线程名称：" +
                            Thread.currentThread().getName()
            );
        }
    }
}
