
package thread;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Semaphore;
import java.util.concurrent.BrokenBarrierException;

public class ConcurrencyToolsDemo {

    public static void main(String[] args)
            throws InterruptedException {

        System.out.println("===== CountDownLatch 演示 =====");
        demoCountDownLatch();

        System.out.println("\n===== CyclicBarrier 演示 =====");
        demoCyclicBarrier();

        System.out.println("\n===== Semaphore 演示 =====");
        demoSemaphore();

        System.out.println("\n所有并发任务执行完成");
    }


    // 第一部分：CountDownLatch
    public static void demoCountDownLatch()
            throws InterruptedException {

        // 设置倒计时为 3
        CountDownLatch latch = new CountDownLatch(3);

        for (int i = 1; i <= 3; i++) {

            int workerId = i;

            new Thread(() -> {

                try {

                    Thread.sleep(500L * workerId);

                    System.out.println(
                            "工作线程 " + workerId + " 完成准备"
                    );

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();

                } finally {

                    // 倒计时减 1
                    latch.countDown();
                }

            }).start();
        }

        System.out.println("主线程等待三个任务完成");

        // 等待倒计时归零
        latch.await();

        System.out.println("三个任务全部完成，主线程继续执行");
    }


    // 第二部分：CyclicBarrier
    public static void demoCyclicBarrier()
            throws InterruptedException {

        int threadCount = 3;

        // 三个线程全部到达屏障后，执行回调
        CyclicBarrier barrier = new CyclicBarrier(
                threadCount,
                () -> System.out.println("所有线程已经到达屏障")
        );

        Thread[] threads = new Thread[threadCount];

        for (int i = 1; i <= threadCount; i++) {

            int workerId = i;

            threads[i - 1] = new Thread(() -> {

                try {

                    Thread.sleep(300L * workerId);

                    System.out.println(
                            "工作线程 " + workerId + " 准备完成，等待其他线程"
                    );

                    // 等待其他线程到达
                    barrier.await();

                    System.out.println(
                            "工作线程 " + workerId + " 通过屏障"
                    );

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();

                } catch (BrokenBarrierException e) {

                    System.out.println("屏障已经损坏");

                }

            });

            threads[i - 1].start();
        }

        // 等待所有线程完成
        for (Thread thread : threads) {
            thread.join();
        }
    }


    // 第三部分：Semaphore
    public static void demoSemaphore()
            throws InterruptedException {

        // 只允许两个线程同时进入
        Semaphore semaphore = new Semaphore(2);

        CountDownLatch finished = new CountDownLatch(5);

        for (int i = 1; i <= 5; i++) {

            int workerId = i;

            new Thread(() -> {

                boolean acquired = false;

                try {

                    // 获取一个许可
                    semaphore.acquire();

                    acquired = true;

                    System.out.println(
                            "线程 " + workerId +
                                    " 进入资源区域，剩余许可：" +
                                    semaphore.availablePermits()
                    );

                    Thread.sleep(1000);

                    System.out.println(
                            "线程 " + workerId + " 离开资源区域"
                    );

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();

                } finally {

                    // 只有真正获取许可后才能释放
                    if (acquired) {
                        semaphore.release();
                    }

                    finished.countDown();
                }

            }).start();
        }

        // 等待五个任务结束
        finished.await();

        System.out.println("所有资源访问任务结束");
    }
}
