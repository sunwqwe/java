package collection;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {
    public static void main(String[] args) {
        Map<String, Integer> inventory = new HashMap<>();
        inventory.put("键盘", 10);
        inventory.put("鼠标", 20);
        inventory.put("显示器", 5);

        System.out.println("键盘库存：" + inventory.get("键盘"));
        System.out.println("不存在时默认值：" + inventory.getOrDefault("耳机", 0));
        inventory.putIfAbsent("耳机", 8);
        inventory.remove("鼠标");

        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        System.out.println("是否存在显示器：" + inventory.containsKey("显示器"));
    }
}
