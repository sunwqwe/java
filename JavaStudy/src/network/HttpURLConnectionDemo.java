
package network;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class HttpURLConnectionDemo {

    public static void main(String[] args) {

        HttpURLConnection connection = null;

        try {

            // 1. 创建 URL
            URL url = new URL("https://example.com");

            // 2. 建立 HTTP 连接
            connection =
                    (HttpURLConnection) url.openConnection();

            // 3. 设置请求方式
            connection.setRequestMethod("GET");

            // 4. 设置连接和读取超时时间
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);

            // 5. 设置请求头
            connection.setRequestProperty(
                    "User-Agent",
                    "JavaStudy/1.0"
            );

            connection.setRequestProperty(
                    "Accept",
                    "text/html"
            );

            // 6. 获取 HTTP 状态码
            int statusCode = connection.getResponseCode();

            System.out.println("HTTP 状态码：" + statusCode);

            System.out.println(
                    "响应类型：" + connection.getContentType()
            );

            // 7. 根据状态码选择响应流
            InputStream inputStream;

            if (statusCode >= 200 && statusCode < 400) {
                inputStream = connection.getInputStream();
            } else {
                inputStream = connection.getErrorStream();
            }

            if (inputStream != null) {

                // 8. 读取服务器响应
                try (
                        BufferedReader reader =
                                new BufferedReader(
                                        new InputStreamReader(
                                                inputStream,
                                                StandardCharsets.UTF_8
                                        )
                                )
                ) {

                    System.out.println("===== 服务器响应内容 =====");

                    String line;
                    int count = 0;

                    while ((line = reader.readLine()) != null
                            && count < 10) {

                        System.out.println(line);
                        count++;
                    }
                }
            }

            System.out.println("HTTP 请求完成");

        } catch (Exception e) {

            System.out.println(
                    "HTTP 请求失败：" + e.getMessage()
            );

        } finally {

            // 9. 释放连接资源
            if (connection != null) {
                connection.disconnect();
            }
        }
    }
}
