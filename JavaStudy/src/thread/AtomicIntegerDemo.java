
package thread;

import java.util.concurrent.atomic.AtomicInteger;

public class AtomicIntegerDemo {

    public static void main(String[] args)
            throws InterruptedException {

        // 创建原子整数
        AtomicInteger count = new AtomicInteger(0);

        // 创建 10 个线程
        int threadCount = 10;

        // 每个线程执行 100000 次
        int times = 100000;

        Thread[] threads = new Thread[threadCount];

        // 创建并启动线程
        for (int i = 0; i < threadCount; i++) {

            threads[i] = new Thread(() -> {

                for (int j = 0; j < times; j++) {

                    // 原子递增
                    count.incrementAndGet();

                }

            });

            threads[i].start();
        }

        // 等待所有线程完成
        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println("AtomicInteger 结果：" + count.get());

        System.out.println(
                "理论正确结果：" + (threadCount * times)
        );


        // CAS 操作演示
        AtomicInteger stock = new AtomicInteger(100);

        // 当前值为 100，将它修改为 90
        boolean success = stock.compareAndSet(100, 90);

        System.out.println("第一次 CAS 是否成功：" + success);
        System.out.println("当前库存：" + stock.get());

        // 当前值已经是 90，再尝试将 100 改成 80
        boolean failed = stock.compareAndSet(100, 80);

        System.out.println("第二次 CAS 是否成功：" + failed);
        System.out.println("当前库存：" + stock.get());
    }
}
