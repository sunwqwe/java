
package network;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class TcpServer {

    public static void main(String[] args) {

        // 创建服务器并监听 8888 端口
        try (ServerSocket serverSocket = new ServerSocket(8888)) {

            System.out.println("服务器已启动，监听端口：8888");
            System.out.println("等待客户端连接...");

            // 等待客户端连接
            try (
                    Socket socket = serverSocket.accept();

                    BufferedReader reader = new BufferedReader(
                            new InputStreamReader(
                                    socket.getInputStream(),
                                    StandardCharsets.UTF_8
                            )
                    );

                    BufferedWriter writer = new BufferedWriter(
                            new OutputStreamWriter(
                                    socket.getOutputStream(),
                                    StandardCharsets.UTF_8
                            )
                    )
            ) {

                System.out.println(
                        "客户端已连接：" +
                                socket.getInetAddress().getHostAddress()
                );

                // 接收客户端消息
                String message = reader.readLine();

                System.out.println("收到客户端消息：" + message);

                // 回复客户端
                writer.write("你好，客户端！服务器已收到：" + message);
                writer.newLine();
                writer.flush();

                System.out.println("回复已发送。");
            }

            System.out.println("服务器结束。");

        } catch (IOException e) {

            System.out.println("服务器发生错误：" + e.getMessage());
        }
    }
}
