package lambda;

@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}

public class LambdaDemo {
    public static void main(String[] args) {
        Calculator add = (a, b) -> a + b;
        Calculator multiply = (a, b) -> a * b;

        System.out.println("相加：" + add.calculate(4, 5));
        System.out.println("相乘：" + multiply.calculate(4, 5));
    }
}
