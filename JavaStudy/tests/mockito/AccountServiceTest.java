
package mockito;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AccountServiceTest {

    private AccountRepository repository;
    private AccountService service;

    @BeforeEach
    void setUp() {

        // 创建模拟对象
        repository = mock(AccountRepository.class);

        // 注入模拟对象
        service = new AccountService(repository);
    }

    // 测试一：查询存在的账户
    @Test
    void testFindExistingAccount() {

        Account account = new Account(1, "sunwei");

        // 设置模拟返回结果
        when(repository.findById(1))
                .thenReturn(account);

        String username = service.getUsernameById(1);

        assertEquals("sunwei", username);

        // 验证查询方法被调用
        verify(repository).findById(1);

        System.out.println("账户查询测试通过");
    }

    // 测试二：查询不存在的账户
    @Test
    void testFindMissingAccount() {

        when(repository.findById(999))
                .thenReturn(null);

        String username = service.getUsernameById(999);

        assertNull(username);

        verify(repository).findById(999);

        System.out.println("不存在账户测试通过");
    }

    // 测试三：成功注册账户
    @Test
    void testRegisterAccount() {

        Account account = new Account(2, "zhangsan");

        when(repository.findById(2))
                .thenReturn(null);

        when(repository.save(account))
                .thenReturn(true);

        boolean result = service.register(account);

        assertTrue(result);

        // 验证保存方法被调用
        verify(repository).save(account);

        System.out.println("账户注册测试通过");
    }

    // 测试四：禁止重复注册
    @Test
    void testDuplicateRegistration() {

        Account existing = new Account(3, "lisi");

        Account newAccount = new Account(3, "wangwu");

        when(repository.findById(3))
                .thenReturn(existing);

        boolean result = service.register(newAccount);

        assertFalse(result);

        // 验证重复账户没有被保存
        verify(repository, never())
                .save(any(Account.class));

        System.out.println("重复注册测试通过");
    }


    // 测试五：查询非法 ID
    @Test
    void testInvalidQueryId() {

        assertThrows(IllegalArgumentException.class, () -> {
            service.getUsernameById(0);
        });

        verify(repository, never()).findById(anyLong());

        System.out.println("非法 ID 查询测试通过");
    }

    // 测试六：注册 null 账户
    @Test
    void testRegisterNullAccount() {

        assertThrows(IllegalArgumentException.class, () -> {
            service.register(null);
        });

        verify(repository, never()).findById(anyLong());

        System.out.println("空账户注册测试通过");
    }

    // 测试七：注册非法 ID
    @Test
    void testRegisterInvalidId() {

        Account account = new Account(0, "zhangsan");

        assertThrows(IllegalArgumentException.class, () -> {
            service.register(account);
        });

        verify(repository, never()).findById(anyLong());

        System.out.println("非法 ID 注册测试通过");
    }

    // 测试八：注册 null 用户名
    @Test
    void testRegisterNullUsername() {

        Account account = new Account(4, null);

        assertThrows(IllegalArgumentException.class, () -> {
            service.register(account);
        });

        verify(repository, never()).findById(anyLong());

        System.out.println("空用户名注册测试通过");
    }

    // 测试九：注册空白用户名
    @Test
    void testRegisterBlankUsername() {

        Account account = new Account(5, "   ");

        assertThrows(IllegalArgumentException.class, () -> {
            service.register(account);
        });

        verify(repository, never()).findById(anyLong());

        System.out.println("空白用户名注册测试通过");
    }

}
