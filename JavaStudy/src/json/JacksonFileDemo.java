
package json;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class JacksonFileDemo {

    public static void main(String[] args) {

        try {

            ObjectMapper mapper = new ObjectMapper();

            // 1. 创建 Java 对象
            User user = new User(
                    "sunwei",
                    23,
                    "Java",
                    true
            );

            // 2. 创建保存目录和文件路径
            Path filePath = Paths.get("data", "user.json")
                    .toAbsolutePath();

            Files.createDirectories(filePath.getParent());

            // 3. 将 Java 对象写入 JSON 文件
            mapper.writerWithDefaultPrettyPrinter()
                    .writeValue(filePath.toFile(), user);

            System.out.println("===== JSON 文件写入 =====");
            System.out.println("文件保存成功：" + filePath);


            // 4. 检查文件是否存在
            System.out.println("\n===== 文件检查 =====");

            System.out.println(
                    "文件是否存在：" + Files.exists(filePath)
            );

            System.out.println(
                    "文件大小：" + Files.size(filePath) + " 字节"
            );


            // 5. 从 JSON 文件读取 Java 对象
            User readUser = mapper.readValue(
                    filePath.toFile(),
                    User.class
            );

            System.out.println("\n===== JSON 文件读取 =====");

            System.out.println(readUser);


            // 6. 修改读取后的对象
            readUser.setAge(24);
            readUser.setLanguage("Java Backend");

            // 7. 将修改后的对象重新保存
            mapper.writerWithDefaultPrettyPrinter()
                    .writeValue(filePath.toFile(), readUser);

            System.out.println("\n===== 更新 JSON 文件 =====");

            System.out.println("用户年龄已更新");
            System.out.println("学习语言已更新");


            // 8. 再次读取文件，验证数据是否保存
            User finalUser = mapper.readValue(
                    filePath.toFile(),
                    User.class
            );

            System.out.println("\n===== 最终读取结果 =====");

            System.out.println(finalUser);

            System.out.println("\nJSON 文件读写完成");

        } catch (IOException e) {

            System.out.println("文件操作失败：" + e.getMessage());

            e.printStackTrace();
        }
    }
}
