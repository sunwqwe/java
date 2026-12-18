package generic;

import java.util.Arrays;
import java.util.List;

public class WildcardDemo {
    static double sumNumbers(List<? extends Number> numbers) {
        double sum = 0;
        for (Number number : numbers) {
            sum += number.doubleValue();
        }
        return sum;
    }

    static void addIntegers(List<? super Integer> destination) {
        destination.add(10);
        destination.add(20);
    }

    static void printAll(List<?> values) {
        for (Object value : values) {
            System.out.println(value);
        }
    }

    public static void main(String[] args) {
        List<Integer> integers = Arrays.asList(1, 2, 3);
        System.out.println("数字总和：" + sumNumbers(integers));

        List<Number> destination = new java.util.ArrayList<>();
        addIntegers(destination);
        printAll(destination);
    }
}
