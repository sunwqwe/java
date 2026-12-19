
package json;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class UserAdvancedTest {

    private static ObjectMapper mapper;

    private User user;

    // 所有测试执行之前，只执行一次
    @BeforeAll
    static void beforeAll() {

        mapper = new ObjectMapper();

        System.out.println("===== 测试开始 =====");
    }

    // 每个测试方法执行之前执行
    @BeforeEach
    void setUp() {

        user = new User(
                "sunwei",
                23,
                "Java",
                true
        );

        System.out.println("初始化测试数据");
    }

    // 每个测试方法执行之后执行
    @AfterEach
    void tearDown() {

        System.out.println("清理测试数据");
    }

    // 所有测试执行结束之后，只执行一次
    @AfterAll
    static void afterAll() {

        System.out.println("===== 所有测试结束 =====");
    }


    // 第一部分：参数化测试
    @ParameterizedTest
    @CsvSource({
            "sunwei, 23, Java",
            "zhangsan, 25, C++",
            "lisi, 22, Python"
    })
    void testUserData(
            String username,
            int age,
            String language
    ) {

        User testUser = new User(
                username,
                age,
                language,
                true
        );

        assertEquals(username, testUser.getUsername());
        assertEquals(age, testUser.getAge());
        assertEquals(language, testUser.getLanguage());

        System.out.println(
                "参数测试通过：" + username
        );
    }


    // 第二部分：异常测试
    @Test
    void testInvalidJson() {

        String invalidJson = "{\"username\":";

        assertThrows(
                JsonProcessingException.class,
                () -> mapper.readValue(
                        invalidJson,
                        User.class
                )
        );

        System.out.println("JSON 异常测试通过");
    }


    // 第三部分：JSON 正常转换测试
    @Test
    void testJsonConversion() throws Exception {

        String json = mapper.writeValueAsString(user);

        User result = mapper.readValue(
                json,
                User.class
        );

        assertEquals(user.getUsername(), result.getUsername());
        assertEquals(user.getAge(), result.getAge());

        System.out.println("JSON 转换测试通过");
    }
}
