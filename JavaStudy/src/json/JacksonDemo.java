
package json;

import com.fasterxml.jackson.databind.ObjectMapper;

public class JacksonDemo {

    public static void main(String[] args) {

        try {

            // 创建 Jackson 对象
            ObjectMapper mapper = new ObjectMapper();

            // 第一部分：Java 对象
            User user = new User(
                    "sunwei",
                    23,
                    "Java",
                    true
            );

            System.out.println("===== 原始 Java 对象 =====");
            System.out.println(user);


            // 第二部分：序列化
            // Java 对象转换成 JSON 字符串
            String json = mapper.writeValueAsString(user);

            System.out.println("\n===== Java 对象转 JSON =====");
            System.out.println(json);


            // 第三部分：格式化 JSON
            String prettyJson = mapper
                    .writerWithDefaultPrettyPrinter()
                    .writeValueAsString(user);

            System.out.println("\n===== 格式化 JSON =====");
            System.out.println(prettyJson);


            // 第四部分：反序列化
            // JSON 字符串转换成 Java 对象
            User newUser = mapper.readValue(json, User.class);

            System.out.println("\n===== JSON 转 Java 对象 =====");
            System.out.println(newUser);


            // 第五部分：修改对象数据
            newUser.setAge(24);
            newUser.setLanguage("Java Backend");

            System.out.println("\n===== 修改后的对象 =====");
            System.out.println(newUser);


            // 第六部分：重新转换成 JSON
            String updatedJson =
                    mapper.writeValueAsString(newUser);

            System.out.println("\n===== 最终 JSON =====");
            System.out.println(updatedJson);

        } catch (Exception e) {

            System.out.println("JSON 处理失败：" + e.getMessage());

            e.printStackTrace();
        }
    }
}
