
package thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ExecutionException;

public class ThreadPoolDemo {

    public static void main(String[] args) {

        // 创建一个固定大小为 2 的线程池
        ExecutorService pool =
                Executors.newFixedThreadPool(2);

        try {

            // 提交三个 Runnable 任务
            for (int i = 1; i <= 3; i++) {

                final int taskId = i;

                pool.execute(() -> {

                    System.out.println(
                            "任务 " + taskId +
                                    " 正在执行，线程：" +
                                    Thread.currentThread().getName()
                    );

                });
            }

            // 提交一个 Callable 任务
            Future<Integer> future = pool.submit(() -> {

                System.out.println(
                        "Callable 正在执行，线程：" +
                                Thread.currentThread().getName()
                );

                return 100 + 200;
            });

            // 获取 Callable 的返回结果
            Integer result = future.get();

            System.out.println("任务计算结果：" + result);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            System.out.println("主线程被中断");

        } catch (ExecutionException e) {

            System.out.println("任务执行异常：" + e.getCause());

        } finally {

            // 关闭线程池，不再接收新任务
            pool.shutdown();

            System.out.println("线程池已关闭");
        }
    }
}
