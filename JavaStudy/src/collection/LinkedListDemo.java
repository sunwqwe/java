package collection;

import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> tasks = new LinkedList<>();
        tasks.add("编写代码");
        tasks.add("运行测试");
        tasks.addFirst("打开 IDEA");
        tasks.addLast("提交 Git");

        System.out.println(tasks);
        System.out.println("队首：" + tasks.getFirst());
        System.out.println("移除队首：" + tasks.removeFirst());
        System.out.println("剩余任务：" + tasks);
    }
}
