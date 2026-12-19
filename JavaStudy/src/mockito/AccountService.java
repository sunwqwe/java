
package mockito;

public class AccountService {

    private final AccountRepository repository;

    public AccountService(AccountRepository repository) {
        if (repository == null) {
            throw new IllegalArgumentException("repository 不能为空");
        }
        this.repository = repository;
    }

    // 根据 ID 查询用户名
    public String getUsernameById(long id) {

        // 检查 ID
        if (id <= 0) {
            throw new IllegalArgumentException("账户 ID 必须大于 0");
        }

        Account account = repository.findById(id);

        if (account == null) {
            return null;
        }

        return account.getUsername();
    }

    // 注册账户
    public boolean register(Account account) {

        // 检查账户对象
        if (account == null) {
            throw new IllegalArgumentException("账户不能为空");
        }

        // 检查账户 ID
        if (account.getId() <= 0) {
            throw new IllegalArgumentException("账户 ID 必须大于 0");
        }

        // 检查用户名
        if (account.getUsername() == null
                || account.getUsername().trim().isEmpty()) {
            throw new IllegalArgumentException("用户名不能为空");
        }

        // 检查账户是否已经存在
        Account existing = repository.findById(account.getId());

        if (existing != null) {
            return false;
        }

        // 保存新账户
        return repository.save(account);
    }
}
