
package network;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public class HttpPostJsonDemo {

    public static void main(String[] args) {

        // 1. 创建 JSON 数据
        String json = """
                {
                    "username": "sunwei",
                    "age": 23,
                    "language": "Java",
                    "learning": true
                }
                """;

        // 2. 创建 HTTP 客户端
        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(5))
                .build();

        // 3. 创建 POST 请求
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://httpbin.org/post"))
                .timeout(Duration.ofSeconds(10))
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .POST(
                        HttpRequest.BodyPublishers.ofString(
                                json,
                                StandardCharsets.UTF_8
                        )
                )
                .build();

        try {

            // 4. 发送请求并接收响应
            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString(
                            StandardCharsets.UTF_8
                    )
            );

            // 5. 输出 HTTP 状态码
            System.out.println(
                    "HTTP 状态码：" + response.statusCode()
            );

            // 6. 输出响应类型
            System.out.println(
                    "响应类型：" +
                            response.headers()
                                    .firstValue("Content-Type")
                                    .orElse("未知")
            );

            // 7. 输出服务器响应内容
            System.out.println("===== 服务器 JSON 响应 =====");

            System.out.println(response.body());

            System.out.println("POST 请求完成");

        } catch (Exception e) {

            System.out.println(
                    "POST 请求失败：" + e.getMessage()
            );
        }
    }
}
