
package network;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TcpMultiServer {

    public static void main(String[] args) {

        // 创建线程池，最多使用 5 个工作线程
        ExecutorService pool = Executors.newFixedThreadPool(5);

        try (ServerSocket serverSocket = new ServerSocket(8888)) {

            System.out.println("多客户端服务器已启动");
            System.out.println("监听端口：8888");

            while (true) {

                // 等待客户端连接
                Socket clientSocket = serverSocket.accept();

                System.out.println(
                        "新客户端连接：" +
                                clientSocket.getRemoteSocketAddress()
                );

                // 将客户端交给线程池处理
                pool.execute(() -> handleClient(clientSocket));
            }

        } catch (IOException e) {

            System.out.println("服务器错误：" + e.getMessage());

        } finally {

            pool.shutdown();
        }
    }

    // 单独处理一个客户端
    private static void handleClient(Socket socket) {

        try (
                Socket client = socket;

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(
                                client.getInputStream(),
                                StandardCharsets.UTF_8
                        )
                );

                BufferedWriter writer = new BufferedWriter(
                        new OutputStreamWriter(
                                client.getOutputStream(),
                                StandardCharsets.UTF_8
                        )
                )
        ) {

            String message;

            // 持续接收客户端消息，直到客户端断开连接
            while ((message = reader.readLine()) != null) {

                System.out.println(
                        Thread.currentThread().getName() +
                                " 收到消息：" + message
                );

                writer.write("服务器收到：" + message);
                writer.newLine();
                writer.flush();
            }

            System.out.println("客户端已断开连接");

        } catch (IOException e) {

            System.out.println(
                    "客户端通信异常：" + e.getMessage()
            );
        }
    }
}
