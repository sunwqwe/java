package io;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ByteStreamDemo {
    public static void main(String[] args) {
        String fileName = "binary-demo.dat";

        try (FileOutputStream output = new FileOutputStream(fileName)) {
            output.write(new byte[]{65, 66, 67, 68});
            System.out.println("字节写入成功！");
        } catch (IOException e) {
            System.out.println("写入失败：" + e.getMessage());
            return;
        }

        try (FileInputStream input = new FileInputStream(fileName)) {
            int data;
            System.out.print("读取结果：");
            while ((data = input.read()) != -1) {
                System.out.print((char) data);
            }
            System.out.println();
        } catch (IOException e) {
            System.out.println("读取失败：" + e.getMessage());
        }
    }
}
