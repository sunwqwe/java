package basic;

import java.util.Arrays;

public class ArraysDemo {
    public static void main(String[] args) {
        int[] scores = {60, 75, 85, 90, 95};
        int sum = 0;
        int max = scores[0];
        int min = scores[0];

        for (int score : scores) {
            sum += score;
            if (score > max) max = score;
            if (score < min) min = score;
        }

        double average = (double) sum / scores.length;
        System.out.println("成绩：" + Arrays.toString(scores));
        System.out.println("总分：" + sum);
        System.out.println("最高分：" + max);
        System.out.println("最低分：" + min);
        System.out.println("平均分：" + average);

        int[][] matrix = {{1, 2, 3}, {4, 5, 6}};
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }
}
