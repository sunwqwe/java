
package network;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;

public class UdpServer {

    public static void main(String[] args) {

        // 监听 UDP 8889 端口
        try (DatagramSocket socket = new DatagramSocket(8889)) {

            System.out.println("UDP 服务端已启动");
            System.out.println("正在监听端口：8889");

            // 创建接收缓冲区
            byte[] buffer = new byte[1024];

            // 创建接收数据包
            DatagramPacket receivePacket =
                    new DatagramPacket(buffer, buffer.length);

            // 接收客户端数据
            socket.receive(receivePacket);

            // 获取实际接收到的数据
            String message = new String(
                    receivePacket.getData(),
                    receivePacket.getOffset(),
                    receivePacket.getLength(),
                    StandardCharsets.UTF_8
            );

            // 获取客户端地址和端口
            InetAddress clientAddress =
                    receivePacket.getAddress();

            int clientPort = receivePacket.getPort();

            System.out.println("客户端 IP：" + clientAddress);
            System.out.println("客户端端口：" + clientPort);
            System.out.println("收到客户端消息：" + message);

            // 准备回复消息
            String response = "UDP 服务端已经收到：" + message;

            byte[] responseData =
                    response.getBytes(StandardCharsets.UTF_8);

            // 创建发送数据包
            DatagramPacket sendPacket = new DatagramPacket(
                    responseData,
                    responseData.length,
                    clientAddress,
                    clientPort
            );

            // 发送回复
            socket.send(sendPacket);

            System.out.println("回复发送成功");

        } catch (Exception e) {

            System.out.println("服务端发生错误：" + e.getMessage());
        }
    }
}
