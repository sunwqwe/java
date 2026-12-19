
package json;

public class User {

    private String username;
    private int age;
    private String language;
    private boolean learning;

    // 无参构造方法
    public User() {
    }

    // 有参构造方法
    public User(String username, int age,
                String language, boolean learning) {

        this.username = username;
        this.age = age;
        this.language = language;
        this.learning = learning;
    }

    // Getter 和 Setter
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public boolean isLearning() {
        return learning;
    }

    public void setLearning(boolean learning) {
        this.learning = learning;
    }

    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", age=" + age +
                ", language='" + language + '\'' +
                ", learning=" + learning +
                '}';
    }
}
