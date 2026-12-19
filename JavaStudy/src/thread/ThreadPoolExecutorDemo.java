
package thread;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class ThreadPoolExecutorDemo {

    public static void main(String[] args)
            throws InterruptedException {

        // 等待三个工作线程准备完成
        CountDownLatch ready = new CountDownLatch(3);

        // 控制三个工作线程同时开始执行
        CountDownLatch startSignal = new CountDownLatch(1);

        // 创建线程池
        ThreadPoolExecutor pool = new ThreadPoolExecutor(
                2,                          // 核心线程数
                3,                          // 最大线程数
                10,                         // 空闲线程存活时间
                TimeUnit.SECONDS,           // 时间单位
                new ArrayBlockingQueue<>(2), // 等待队列容量
                Executors.defaultThreadFactory(),
                new ThreadPoolExecutor.AbortPolicy()
        );

        try {

            // 连续提交 6 个任务
            for (int i = 1; i <= 6; i++) {

                final int taskId = i;

                try {

                    pool.execute(() -> {

                        // 标记工作线程已经启动
                        ready.countDown();

                        try {

                            // 等待主线程统一放行
                            startSignal.await();

                            System.out.println(
                                    "任务 " + taskId +
                                            " 正在执行，线程：" +
                                            Thread.currentThread().getName()
                            );

                        } catch (InterruptedException e) {

                            Thread.currentThread().interrupt();
                        }
                    });

                    System.out.println("任务 " + taskId + " 提交成功");

                } catch (RejectedExecutionException e) {

                    System.out.println("任务 " + taskId + " 被拒绝");
                }
            }

            // 确认三个工作线程都已经启动
            ready.await();

            System.out.println("\n===== 线程池当前状态 =====");

            System.out.println("核心线程数：" + pool.getCorePoolSize());

            System.out.println("最大线程数：" + pool.getMaximumPoolSize());

            System.out.println("当前线程数：" + pool.getPoolSize());

            System.out.println("活跃线程数：" + pool.getActiveCount());

            System.out.println("等待队列任务数：" + pool.getQueue().size());

        } finally {

            // 放行工作线程
            startSignal.countDown();

            // 关闭线程池
            pool.shutdown();
        }

        // 等待所有任务完成
        if (!pool.awaitTermination(10, TimeUnit.SECONDS)) {

            pool.shutdownNow();

            System.out.println("线程池等待超时");
        }

        System.out.println("\n所有任务执行完成");
    }
}
