
package json;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

public class JacksonCollectionDemo {

    public static void main(String[] args) {

        try {

            ObjectMapper mapper = new ObjectMapper();

            // =================================
            // 第一部分：List 和 JSON 相互转换
            // =================================

            System.out.println("===== List 转 JSON =====");

            List<User> users = List.of(
                    new User("sunwei", 23, "Java", true),
                    new User("zhangsan", 25, "C++", false),
                    new User("lisi", 22, "Python", true)
            );

            String listJson = mapper
                    .writerWithDefaultPrettyPrinter()
                    .writeValueAsString(users);

            System.out.println(listJson);

            // JSON 转 List<User>
            List<User> userList = mapper.readValue(
                    listJson,
                    new TypeReference<List<User>>() {}
            );

            System.out.println("\n===== JSON 转 List =====");

            for (User user : userList) {
                System.out.println(user);
            }


            // =================================
            // 第二部分：Map 和 JSON 相互转换
            // =================================

            System.out.println("\n===== Map 转 JSON =====");

            Map<String, User> userMap = new LinkedHashMap<>();

            userMap.put("1001",
                    new User("sunwei", 23, "Java", true));

            userMap.put("1002",
                    new User("zhangsan", 25, "C++", false));

            String mapJson = mapper
                    .writerWithDefaultPrettyPrinter()
                    .writeValueAsString(userMap);

            System.out.println(mapJson);

            // JSON 转 Map
            Map<String, User> resultMap = mapper.readValue(
                    mapJson,
                    new TypeReference<Map<String, User>>() {}
            );

            System.out.println("\n===== JSON 转 Map =====");

            resultMap.forEach((id, user) ->
                    System.out.println(id + " -> " + user)
            );


            // =================================
            // 第三部分：嵌套对象转换
            // =================================

            System.out.println("\n===== 嵌套对象转 JSON =====");

            Address address = new Address(
                    "贵州省",
                    "六盘水市"
            );

            UserProfile profile = new UserProfile(
                    new User("sunwei", 23, "Java", true),
                    address,
                    List.of("Java", "网络编程", "并发编程")
            );

            String profileJson = mapper
                    .writerWithDefaultPrettyPrinter()
                    .writeValueAsString(profile);

            System.out.println(profileJson);

            // JSON 转嵌套对象
            UserProfile resultProfile = mapper.readValue(
                    profileJson,
                    UserProfile.class
            );

            System.out.println("\n===== JSON 转嵌套对象 =====");

            System.out.println(
                    "用户名：" +
                            resultProfile.getUser().getUsername()
            );

            System.out.println(
                    "所在省份：" +
                            resultProfile.getAddress().getProvince()
            );

            System.out.println(
                    "所在城市：" +
                            resultProfile.getAddress().getCity()
            );

            System.out.println(
                    "掌握技能：" +
                            resultProfile.getSkills()
            );

            System.out.println("\n所有 JSON 转换完成");

        } catch (Exception e) {

            System.out.println("JSON 处理失败：" + e.getMessage());

            e.printStackTrace();
        }
    }


    // 地址类
    public static class Address {

        private String province;
        private String city;

        public Address() {
        }

        public Address(String province, String city) {
            this.province = province;
            this.city = city;
        }

        public String getProvince() {
            return province;
        }

        public void setProvince(String province) {
            this.province = province;
        }

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }
    }


    // 用户资料嵌套类
    public static class UserProfile {

        private User user;
        private Address address;
        private List<String> skills;

        public UserProfile() {
        }

        public UserProfile(
                User user,
                Address address,
                List<String> skills
        ) {
            this.user = user;
            this.address = address;
            this.skills = skills;
        }

        public User getUser() {
            return user;
        }

        public void setUser(User user) {
            this.user = user;
        }

        public Address getAddress() {
            return address;
        }

        public void setAddress(Address address) {
            this.address = address;
        }

        public List<String> getSkills() {
            return skills;
        }

        public void setSkills(List<String> skills) {
            this.skills = skills;
        }
    }
}
