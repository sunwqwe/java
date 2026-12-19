
package thread;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class RunnableCallableDemo {

    public static void main(String[] args) {

        // 第一种：Runnable
        Runnable runnableTask = () -> {

            System.out.println(
                    "Runnable执行线程：" +
                            Thread.currentThread().getName()
            );

        };

        Thread runnableThread =
                new Thread(runnableTask, "Runnable线程");

        runnableThread.start();


        // 第二种：Callable
        Callable<Integer> callableTask = () -> {

            System.out.println(
                    "Callable执行线程：" +
                            Thread.currentThread().getName()
            );

            return 100 + 200;
        };


        // FutureTask负责接收Callable任务
        FutureTask<Integer> futureTask =
                new FutureTask<>(callableTask);

        Thread callableThread =
                new Thread(futureTask, "Callable线程");

        callableThread.start();


        // 获取Callable返回结果
        try {

            Integer result = futureTask.get();

            System.out.println("Callable返回结果：" + result);

            runnableThread.join();

            System.out.println("所有任务执行完成");

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println("主线程被中断");

        } catch (ExecutionException e) {

            System.out.println("任务执行失败：" + e.getCause());

        }

    }
}
