
package network;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;

public class UdpClient {

    public static void main(String[] args) {

        try (DatagramSocket socket = new DatagramSocket()) {

            // 设置接收超时，避免一直等待
            socket.setSoTimeout(5000);

            // 获取服务器地址
            InetAddress serverAddress =
                    InetAddress.getByName("127.0.0.1");

            // 准备发送消息
            String message = "你好，UDP 服务端！";

            byte[] data =
                    message.getBytes(StandardCharsets.UTF_8);

            // 创建发送数据包
            DatagramPacket sendPacket = new DatagramPacket(
                    data,
                    data.length,
                    serverAddress,
                    8889
            );

            // 发送数据
            socket.send(sendPacket);

            System.out.println("客户端发送：" + message);

            // 创建接收缓冲区
            byte[] buffer = new byte[1024];

            DatagramPacket receivePacket =
                    new DatagramPacket(buffer, buffer.length);

            // 接收服务端回复
            socket.receive(receivePacket);

            String response = new String(
                    receivePacket.getData(),
                    receivePacket.getOffset(),
                    receivePacket.getLength(),
                    StandardCharsets.UTF_8
            );

            System.out.println("服务端回复：" + response);

        } catch (java.net.SocketTimeoutException e) {

            System.out.println("接收超时，服务端没有及时回复");

        } catch (Exception e) {

            System.out.println("客户端发生错误：" + e.getMessage());
        }
    }
}
