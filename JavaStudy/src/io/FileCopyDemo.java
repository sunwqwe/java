package io;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileCopyDemo {
    public static void main(String[] args) {
        String source = "source.txt";
        String destination = "copy.txt";

        try (FileOutputStream create = new FileOutputStream(source)) {
            create.write("文件复制测试：Java I/O".getBytes(java.nio.charset.StandardCharsets.UTF_8));
        } catch (IOException e) {
            System.out.println("创建源文件失败：" + e.getMessage());
            return;
        }

        byte[] buffer = new byte[1024];
        int length;

        try (FileInputStream input = new FileInputStream(source);
             FileOutputStream output = new FileOutputStream(destination)) {
            while ((length = input.read(buffer)) != -1) {
                output.write(buffer, 0, length);
            }
            System.out.println("文件复制成功：" + destination);
        } catch (IOException e) {
            System.out.println("复制失败：" + e.getMessage());
        }
    }
}
