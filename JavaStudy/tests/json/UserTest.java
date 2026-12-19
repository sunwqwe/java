
package json;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserTest {

    // 测试一：构造方法和 Getter
    @Test
    void testUserConstructor() {

        User user = new User(
                "sunwei",
                23,
                "Java",
                true
        );

        assertEquals("sunwei", user.getUsername());
        assertEquals(23, user.getAge());
        assertEquals("Java", user.getLanguage());
        assertTrue(user.isLearning());

        System.out.println("用户构造方法测试通过");
    }

    // 测试二：Setter 修改数据
    @Test
    void testUserSetter() {

        User user = new User();

        user.setUsername("zhangsan");
        user.setAge(25);
        user.setLanguage("C++");
        user.setLearning(false);

        assertEquals("zhangsan", user.getUsername());
        assertEquals(25, user.getAge());
        assertEquals("C++", user.getLanguage());
        assertFalse(user.isLearning());

        System.out.println("用户 Setter 测试通过");
    }

    // 测试三：Jackson 序列化和反序列化
    @Test
    void testJacksonConversion() throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        User user = new User(
                "sunwei",
                23,
                "Java",
                true
        );

        // Java 对象转换成 JSON
        String json = mapper.writeValueAsString(user);

        assertNotNull(json);
        assertTrue(json.contains("sunwei"));

        // JSON 转换成 Java 对象
        User result = mapper.readValue(json, User.class);

        assertEquals(user.getUsername(), result.getUsername());
        assertEquals(user.getAge(), result.getAge());
        assertEquals(user.getLanguage(), result.getLanguage());
        assertEquals(user.isLearning(), result.isLearning());

        System.out.println("Jackson 转换测试通过");
    }
}
