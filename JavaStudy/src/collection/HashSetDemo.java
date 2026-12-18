package collection;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

class User {
    private final int id;
    private final String name;

    User(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof User user)) return false;
        return id == user.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return id + ":" + name;
    }
}

public class HashSetDemo {
    public static void main(String[] args) {
        Set<String> tags = new HashSet<>();
        tags.add("Java");
        tags.add("安全");
        tags.add("Java");
        System.out.println("字符串去重：" + tags);

        Set<User> users = new HashSet<>();
        users.add(new User(1, "张三"));
        users.add(new User(1, "张三-重复"));
        users.add(new User(2, "李四"));
        System.out.println("按 id 去重：" + users);
    }
}
