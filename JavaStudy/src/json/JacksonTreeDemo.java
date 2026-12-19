
package json;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.node.ArrayNode;

public class JacksonTreeDemo {

    public static void main(String[] args) {

        try {

            ObjectMapper mapper = new ObjectMapper();

            // 原始 JSON 数据
            String json = """
                    {
                        "user": {
                            "username": "sunwei",
                            "age": 23
                        },
                        "address": {
                            "province": "贵州省",
                            "city": "六盘水市"
                        },
                        "skills": [
                            "Java",
                            "网络编程"
                        ],
                        "active": true
                    }
                    """;

            // 第一部分：解析 JSON 树
            JsonNode root = mapper.readTree(json);

            System.out.println("===== 读取 JSON 数据 =====");

            // 读取用户名
            String username = root
                    .path("user")
                    .path("username")
                    .asText();

            System.out.println("用户名：" + username);

            // 读取年龄
            int age = root
                    .path("user")
                    .path("age")
                    .asInt();

            System.out.println("年龄：" + age);

            // 读取城市
            String city = root
                    .path("address")
                    .path("city")
                    .asText();

            System.out.println("城市：" + city);


            // 第二部分：读取 JSON 数组
            System.out.println("\n===== 读取技能数组 =====");

            JsonNode skills = root.path("skills");

            if (skills.isArray()) {

                for (JsonNode skill : skills) {

                    System.out.println(
                            "技能：" + skill.asText()
                    );
                }
            }


            // 第三部分：修改 JSON 对象
            System.out.println("\n===== 修改 JSON 对象 =====");

            // 将根节点转换为 ObjectNode
            ObjectNode objectNode = (ObjectNode) root;

            // 修改用户年龄
            ObjectNode userNode =
                    (ObjectNode) objectNode.path("user");

            userNode.put("age", 24);

            // 修改城市
            ObjectNode addressNode =
                    (ObjectNode) objectNode.path("address");

            addressNode.put("city", "贵阳市");

            // 增加一个字段
            objectNode.put("verified", true);

            System.out.println("年龄已修改");
            System.out.println("城市已修改");
            System.out.println("增加 verified 字段");


            // 第四部分：修改 JSON 数组
            System.out.println("\n===== 修改技能数组 =====");

            ArrayNode skillsArray =
                    (ArrayNode) objectNode.path("skills");

            // 添加新元素
            skillsArray.add("并发编程");

            // 添加第二个新元素
            skillsArray.add("Jackson");

            System.out.println("新增技能完成");


            // 第五部分：输出修改后的 JSON
            System.out.println("\n===== 最终 JSON =====");

            String result = mapper
                    .writerWithDefaultPrettyPrinter()
                    .writeValueAsString(objectNode);

            System.out.println(result);

        } catch (Exception e) {

            System.out.println(
                    "JSON 处理失败：" + e.getMessage()
            );

            e.printStackTrace();
        }
    }
}
