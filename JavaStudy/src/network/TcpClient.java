
package network;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class TcpClient {

    public static void main(String[] args) {

        // 连接本机服务器的 8888 端口
        try (
                Socket socket = new Socket("127.0.0.1", 8888);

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

            System.out.println("客户端已连接服务器");

            // 向服务器发送消息
            writer.write("你好，服务器！");
            writer.newLine();
            writer.flush();

            // 接收服务器回复
            String response = reader.readLine();

            System.out.println("服务器回复：" + response);

            System.out.println("客户端结束。");

        } catch (IOException e) {

            System.out.println("客户端连接失败：" + e.getMessage());
        }
    }
}
