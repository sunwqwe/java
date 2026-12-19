
package thread;

public class SynchronizedDemo {

    // 普通计数器：没有同步保护
    static class Counter {

        private int count = 0;

        public void increment() {
            count++;
        }

        public int getCount() {
            return count;
        }
    }

    // 安全计数器：使用 synchronized
    static class SafeCounter {

        private int count = 0;

        public synchronized void increment() {
            count++;
        }

        public int getCount() {
            return count;
        }
    }

    public static void main(String[] args)
            throws InterruptedException {

        int threadCount = 10;
        int times = 100000;

        Counter counter = new Counter();

        SafeCounter safeCounter = new SafeCounter();

        Thread[] threads = new Thread[threadCount];

        // 测试普通计数器
        for (int i = 0; i < threadCount; i++) {

            threads[i] = new Thread(() -> {

                for (int j = 0; j < times; j++) {
                    counter.increment();
                }

            });

            threads[i].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println(
                "普通计数器结果：" + counter.getCount()
        );

        // 测试 synchronized 计数器
        for (int i = 0; i < threadCount; i++) {

            threads[i] = new Thread(() -> {

                for (int j = 0; j < times; j++) {
                    safeCounter.increment();
                }

            });

            threads[i].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println(
                "安全计数器结果：" + safeCounter.getCount()
        );

        System.out.println(
                "理论正确结果：" + (threadCount * times)
        );
    }
}
