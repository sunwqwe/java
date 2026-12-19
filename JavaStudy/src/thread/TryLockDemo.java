
package thread;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class TryLockDemo {

    public static void main(String[] args)
            throws InterruptedException {

        // 创建两把锁
        Lock lockA = new ReentrantLock();
        Lock lockB = new ReentrantLock();

        // 线程 A：先获取 A，再获取 B
        Thread threadA = new Thread(
                () -> acquireTwoLocks("线程A", lockA, lockB)
        );

        // 线程 B：先获取 B，再获取 A
        Thread threadB = new Thread(
                () -> acquireTwoLocks("线程B", lockB, lockA)
        );

        threadA.start();
        threadB.start();

        // 等待两个线程结束
        threadA.join();
        threadB.join();

        System.out.println("两个线程均已执行结束");
    }

    public static void acquireTwoLocks(
            String name, Lock first, Lock second) {

        while (!Thread.currentThread().isInterrupted()) {

            boolean firstLocked = false;
            boolean secondLocked = false;

            try {

                // 尝试获取第一把锁，最多等待 100 毫秒
                firstLocked = first.tryLock(
                        100, TimeUnit.MILLISECONDS
                );

                if (firstLocked) {

                    // 尝试获取第二把锁
                    secondLocked = second.tryLock(
                            100, TimeUnit.MILLISECONDS
                    );

                    if (secondLocked) {

                        System.out.println(
                                name + " 成功获取两把锁，执行任务"
                        );

                        return;

                    } else {

                        System.out.println(
                                name + " 获取第二把锁失败，准备重试"
                        );
                    }
                }

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

                System.out.println(name + " 被中断");

                return;

            } finally {

                // 先释放第二把锁
                if (secondLocked) {
                    second.unlock();
                }

                // 再释放第一把锁
                if (firstLocked) {
                    first.unlock();
                }
            }

            // 等待一小段时间后重新尝试
            try {

                Thread.sleep(50);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

                return;
            }
        }
    }
}
