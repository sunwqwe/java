
package thread;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureDemo {

    public static void main(String[] args) {

        System.out.println("主线程：" +
                Thread.currentThread().getName());

        // 第一阶段：异步执行任务
        CompletableFuture<Integer> future =
                CompletableFuture.supplyAsync(() -> {

                            System.out.println(
                                    "第一阶段执行线程：" +
                                            Thread.currentThread().getName()
                            );

                            return 100;
                        })

                        // 第二阶段：转换结果
                        .thenApply(value -> {

                            System.out.println("第二阶段：结果乘以 2");

                            return value * 2;
                        })

                        // 第三阶段：继续转换结果
                        .thenApply(value -> {

                            System.out.println("第三阶段：结果加 50");

                            return value + 50;
                        });

        // 等待最终结果
        Integer result = future.join();

        System.out.println("最终计算结果：" + result);


        // 第四阶段：消费结果
        future.thenAccept(value -> {

            System.out.println("消费任务结果：" + value);

        }).join();


        // 第五阶段：异常处理
        CompletableFuture<Integer> errorFuture =
                CompletableFuture.supplyAsync(() -> {

                            int number = 10 / 0;

                            return number;
                        })

                        .exceptionally(exception -> {

                            System.out.println("异步任务发生异常");

                            return -1;
                        });

        System.out.println(
                "异常恢复后的结果：" + errorFuture.join()
        );

        System.out.println("主线程执行结束");
    }
}
