
package thread;

import java.util.Iterator;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;

public class ConcurrentCollectionsDemo {

    public static void main(String[] args)
            throws InterruptedException {

        System.out.println("===== CopyOnWriteArrayList 演示 =====");

        demoCopyOnWriteArrayList();

        System.out.println("\n===== BlockingQueue 演示 =====");

        demoBlockingQueue();

        System.out.println("\n所有任务执行完成");
    }

    // 第一部分：CopyOnWriteArrayList
    public static void demoCopyOnWriteArrayList() {

        CopyOnWriteArrayList<String> list =
                new CopyOnWriteArrayList<>();

        list.add("Java");
        list.add("C++");
        list.add("Python");

        // 创建迭代器，此时记录的是当前数组快照
        Iterator<String> iterator = list.iterator();

        // 修改列表
        list.add("Go");

        System.out.println("原迭代器读取的快照：");

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        System.out.println("当前列表内容：" + list);
    }

    // 第二部分：BlockingQueue
    public static void demoBlockingQueue()
            throws InterruptedException {

        // 创建容量为 2 的阻塞队列
        BlockingQueue<Integer> queue =
                new ArrayBlockingQueue<>(2);

        // 生产者线程
        Thread producer = new Thread(() -> {

            for (int i = 1; i <= 5; i++) {

                try {

                    System.out.println("生产者准备放入：" + i);

                    // 队列满时，等待消费者取出数据
                    queue.put(i);

                    System.out.println("生产者已放入：" + i);

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();

                    return;
                }
            }

            System.out.println("生产者任务完成");

        }, "生产者");

        // 消费者线程
        Thread consumer = new Thread(() -> {

            for (int i = 1; i <= 5; i++) {

                try {

                    // 队列为空时，等待生产者放入数据
                    Integer data = queue.take();

                    System.out.println("消费者取出：" + data);

                    // 模拟处理数据
                    Thread.sleep(500);

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();

                    return;
                }
            }

            System.out.println("消费者任务完成");

        }, "消费者");

        // 启动两个线程
        consumer.start();
        producer.start();

        // 等待两个线程完成
        producer.join();
        consumer.join();

        System.out.println("队列剩余元素：" + queue.size());
    }
}
