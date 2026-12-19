
package network;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TcpMultiClient {

    public static void main(String[] args) {

        ExecutorService pool = Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 3; i++) {

            int clientId = i;

            pool.execute(() -> runClient(clientId));
        }

        pool.shutdown();
    }

    private static void runClient(int clientId) {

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

            System.out.println("客户端 " + clientId + " 已连接");

            for (int i = 1; i <= 3; i++) {

                String message =
                        "客户端 " + clientId + " 的第 " + i + " 条消息";

                writer.write(message);
                writer.newLine();
                writer.flush();

                String response = reader.readLine();

                System.out.println(
                        "客户端 " + clientId +
                                " 收到回复：" + response
                );

                Thread.sleep(300);
            }

        } catch (IOException e) {

            System.out.println(
                    "客户端 " + clientId +
                            " 通信失败：" + e.getMessage()
            );

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
        }
    }
}
