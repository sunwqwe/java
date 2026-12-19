
package thread;

import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockDemo {

    static class SafeCounter {

        private int count = 0;

        // 创建公平锁
        private final ReentrantLock lock =
                new ReentrantLock(true);

        public void increment() {

            // 获取锁
            lock.lock();

            try {

                count++;

            } finally {

                // 一定要释放锁
                lock.unlock();
            }
        }

        public int getCount() {
            return count;
        }

        public boolean isFair() {
            return lock.isFair();
        }
    }

    public static void main(String[] args)
            throws InterruptedException {

        SafeCounter counter = new SafeCounter();

        int threadCount = 10;
        int times = 100000;

        Thread[] threads = new Thread[threadCount];

        // 创建并启动 10 个线程
        for (int i = 0; i < threadCount; i++) {

            threads[i] = new Thread(() -> {

                for (int j = 0; j < times; j++) {
                    counter.increment();
                }

            });

            threads[i].start();
        }

        // 等待所有线程完成
        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println(
                "ReentrantLock 计数结果：" +
                        counter.getCount()
        );

        System.out.println(
                "理论正确结果：" + (threadCount * times)
        );

        System.out.println(
                "是否使用公平锁：" + counter.isFair()
        );
    }
}
