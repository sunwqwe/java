package collection;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("张三");
        names.add("李四");
        names.add("王五");
        names.remove("李四");

        System.out.println("集合：" + names);
        System.out.println("第一个元素：" + names.get(0));
        System.out.println("元素数量：" + names.size());
        System.out.println("是否包含张三：" + names.contains("张三"));
    }
}
