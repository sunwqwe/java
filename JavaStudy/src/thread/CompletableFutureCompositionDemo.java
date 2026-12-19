
package thread;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

public class CompletableFutureCompositionDemo {

    public static void main(String[] args) {

        System.out.println("===== thenCompose 演示 =====");

        demoThenCompose();

        System.out.println("\n===== thenCombine 演示 =====");

        demoThenCombine();

        System.out.println("\n===== allOf 演示 =====");

        demoAllOf();

        System.out.println("\n===== anyOf 演示 =====");

        demoAnyOf();

        System.out.println("\n所有异步任务演示完成");
    }

    // 第一部分：thenCompose
    public static void demoThenCompose() {

        CompletableFuture<String> future =
                CompletableFuture.supplyAsync(() -> {

                    System.out.println("正在查询用户 ID");

                    return 1001;

                }).thenCompose(userId ->

                        CompletableFuture.supplyAsync(() -> {

                            System.out.println(
                                    "正在查询用户信息，ID：" + userId
                            );

                            return "用户-" + userId;
                        })
                );

        System.out.println("用户信息：" + future.join());
    }

    // 第二部分：thenCombine
    public static void demoThenCombine() {

        CompletableFuture<Integer> priceFuture =
                CompletableFuture.supplyAsync(() -> {

                    System.out.println("正在查询商品价格");

                    return 200;
                });

        CompletableFuture<Integer> quantityFuture =
                CompletableFuture.supplyAsync(() -> {

                    System.out.println("正在查询购买数量");

                    return 3;
                });

        CompletableFuture<Integer> totalFuture =
                priceFuture.thenCombine(
                        quantityFuture,
                        (price, quantity) -> price * quantity
                );

        System.out.println("订单总价：" + totalFuture.join());
    }

    // 第三部分：allOf
    public static void demoAllOf() {

        CompletableFuture<String> taskA =
                CompletableFuture.supplyAsync(() -> {

                    sleep(300);

                    System.out.println("任务 A 完成");

                    return "A";
                });

        CompletableFuture<String> taskB =
                CompletableFuture.supplyAsync(() -> {

                    sleep(500);

                    System.out.println("任务 B 完成");

                    return "B";
                });

        CompletableFuture<String> taskC =
                CompletableFuture.supplyAsync(() -> {

                    sleep(700);

                    System.out.println("任务 C 完成");

                    return "C";
                });

        // 等待三个任务全部完成
        CompletableFuture<Void> allFuture =
                CompletableFuture.allOf(taskA, taskB, taskC);

        allFuture.join();

        // allOf 本身不返回各任务的结果
        System.out.println(
                "全部任务完成：" +
                        taskA.join() + "、" +
                        taskB.join() + "、" +
                        taskC.join()
        );
    }

    // 第四部分：anyOf
    public static void demoAnyOf() {

        CompletableFuture<String> fastTask =
                CompletableFuture.supplyAsync(() -> {

                    sleep(200);

                    System.out.println("快速任务完成");

                    return "快速任务";
                });

        CompletableFuture<String> slowTask =
                CompletableFuture.supplyAsync(() -> {

                    sleep(800);

                    System.out.println("慢速任务完成");

                    return "慢速任务";
                });

        // 等待任意一个任务完成
        CompletableFuture<Object> anyFuture =
                CompletableFuture.anyOf(fastTask, slowTask);

        System.out.println(
                "最先完成的结果：" + anyFuture.join()
        );
    }

    // 模拟任务耗时
    private static void sleep(long milliseconds) {

        try {

            Thread.sleep(milliseconds);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            throw new CompletionException(e);
        }
    }
}
