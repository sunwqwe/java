package collection;

import java.util.TreeSet;

public class TreeSetDemo {
    public static void main(String[] args) {
        TreeSet<Integer> scores = new TreeSet<>();
        scores.add(85);
        scores.add(60);
        scores.add(95);
        scores.add(85);

        System.out.println("自动排序并去重：" + scores);
        System.out.println("最低分：" + scores.first());
        System.out.println("最高分：" + scores.last());
        System.out.println("高于 85 的分数：" + scores.higher(85));
    }
}
