package basic;

public class Loops {
    public static void main(String[] args) {
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum += i;
        }
        System.out.println("1 到 100 的和：" + sum);

        int evenSum = 0;
        int number = 1;
        while (number <= 100) {
            if (number % 2 == 0) {
                evenSum += number;
            }
            number++;
        }
        System.out.println("1 到 100 偶数和：" + evenSum);

        int count = 0;
        do {
            count++;
        } while (count < 3);
        System.out.println("do-while 执行次数：" + count);
    }
}
