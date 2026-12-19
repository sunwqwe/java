
package thread;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ConcurrentHashMapDemo {

    public static void main(String[] args)
            throws InterruptedException {

        // 第一部分：基本操作
        ConcurrentHashMap<String, Integer> map =
                new ConcurrentHashMap<>();

        map.put("Java", 100);
        map.put("C++", 90);
        map.put("Python", 85);

        System.out.println("===== 基本操作 =====");

        System.out.println("Java 分数：" + map.get("Java"));

        // 如果不存在才添加
        map.putIfAbsent("Go", 95);

        // 替换数据
        map.replace("C++", 90, 92);

        System.out.println("更新后的 C++ 分数：" + map.get("C++"));

        // 遍历集合
        map.forEach((key, value) ->
                System.out.println(key + "：" + value)
        );


        // 第二部分：多线程并发更新
        System.out.println("\n===== 并发更新测试 =====");

        ConcurrentHashMap<String, Integer> counter =
                new ConcurrentHashMap<>();

        counter.put("访问次数", 0);

        // 创建 10 个线程的线程池
        ExecutorService pool =
                Executors.newFixedThreadPool(10);

        // 每个线程执行 10000 次
        int threadCount = 10;
        int times = 10000;

        for (int i = 0; i < threadCount; i++) {

            pool.execute(() -> {

                for (int j = 0; j < times; j++) {

                    // 原子地更新指定键对应的值
                    counter.merge("访问次数", 1, Integer::sum);

                }

            });
        }

        // 不再接收新任务
        pool.shutdown();

        // 等待线程池任务完成
        if (!pool.awaitTermination(10, TimeUnit.SECONDS)) {

            pool.shutdownNow();

            System.out.println("等待超时，尝试停止线程池");
        }

        System.out.println(
                "实际访问次数：" + counter.get("访问次数")
        );

        System.out.println(
                "理论访问次数：" + (threadCount * times)
        );
    }
}
