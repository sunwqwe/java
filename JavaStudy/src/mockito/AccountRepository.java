
package mockito;

public interface AccountRepository {

    // 根据 ID 查询账户
    Account findById(long id);

    // 保存账户
    boolean save(Account account);
}
