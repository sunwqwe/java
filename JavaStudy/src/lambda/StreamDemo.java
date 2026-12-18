package lambda;

import java.util.Arrays;
import java.util.List;

public class StreamDemo {
    public static void main(String[] args) {
        List<Integer> scores = Arrays.asList(60, 75, 85, 90, 95, 85);

        List<Integer> result = scores.stream()
                .filter(score -> score >= 80)
                .distinct()
                .sorted()
                .toList();

        System.out.println("筛选、去重、排序后：" + result);
        System.out.println("符合条件的人数：" +
                scores.stream().filter(score -> score >= 80).count());
        System.out.println("最高分：" + scores.stream().max(Integer::compareTo).orElse(0));
        System.out.println("每个分数加 5：" +
                scores.stream().map(score -> score + 5).toList());
    }
}
