package logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoggingDemo {

    private static final Logger logger =
            LoggerFactory.getLogger(LoggingDemo.class);

    public static void main(String[] args) {

        // 1. 测试异常堆栈记录
        try {
            int result = 10 / 0;
        } catch (Exception e) {
            logger.error("程序发生异常", e);
        }

        // 2. 测试五种日志级别
        logger.trace("这是一条 TRACE 日志");
        logger.debug("这是一条 DEBUG 日志");
        logger.info("Java 日志系统启动成功");
        logger.warn("这是一条 WARN 警告");
        logger.error("这是一条 ERROR 错误");

        // 3. 测试日志参数化
        String username = "sunwei";
        int age = 23;

        logger.info("用户：{}，年龄：{}", username, age);

        // 4. 测试循环日志写入
        for (int i = 1; i <= 20; i++) {
            logger.info(
                    "日志滚动测试，第 {} 条日志，测试数据：Java Logging System",
                    i
            );
        }

        logger.info("日志滚动测试结束");
    }
}