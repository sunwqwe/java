
package thread;

public class ThreadControlDemo {

    public static void main(String[] args) {

        // 创建子线程
        Thread worker = new Thread(() -> {

            for (int i = 1; i <= 5; i++) {

                System.out.println("子线程执行：" + i);

                try {
                    // 子线程休眠 1 秒
                    Thread.sleep(1000);

                } catch (InterruptedException e) {

                    System.out.println("子线程收到中断信号！");
                    System.out.println("子线程准备结束执行。");

                    return;
                }
            }

            System.out.println("子线程正常执行完毕。");

        }, "工作线程");

        // 启动子线程
        worker.start();

        try {

            // 主线程休眠 300 毫秒
            Thread.sleep(300);

            System.out.println("主线程：发送中断信号");

            // 中断子线程
            worker.interrupt();

            // 主线程等待子线程结束
            System.out.println("主线程：等待子线程结束");

            worker.join();

            System.out.println("主线程：子线程已经结束");

        } catch (InterruptedException e) {

            System.out.println("主线程被中断");

            // 恢复当前线程的中断状态
            Thread.currentThread().interrupt();
        }

        System.out.println("主线程执行结束。");
    }
}
