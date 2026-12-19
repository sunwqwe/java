
package thread;

public class VolatileDemo {

    // 使用 volatile 保证变量的可见性
    private static volatile boolean running = true;

    public static void main(String[] args)
            throws InterruptedException {

        // 创建工作线程
        Thread worker = new Thread(() -> {

            System.out.println("工作线程启动");

            // 当 running 为 true 时持续循环
            while (running) {
                // 等待主线程修改 running
            }

            System.out.println("工作线程检测到 running=false");
            System.out.println("工作线程结束");

        }, "工作线程");

        // 启动工作线程
        worker.start();

        // 主线程休眠 1 秒
        Thread.sleep(1000);

        System.out.println("主线程：准备停止工作线程");

        // 修改共享变量
        running = false;

        // 等待工作线程结束
        worker.join();

        System.out.println("主线程：程序执行结束");
    }
}
