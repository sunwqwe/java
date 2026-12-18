package basic;

public class Operators {
    public static void main(String[] args) {
        int a = 17;
        int b = 5;

        System.out.println("加法：" + (a + b));
        System.out.println("减法：" + (a - b));
        System.out.println("乘法：" + (a * b));
        System.out.println("整数除法：" + (a / b));
        System.out.println("取余：" + (a % b));
        System.out.println("比较 a > b：" + (a > b));
        System.out.println("逻辑组合：" + (a > 10 && b < 10));

        double result = (double) a / b;
        System.out.println("浮点数除法：" + result);
    }
}
