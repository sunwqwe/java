package basic;

public class MethodsDemo {
    public static void main(String[] args) {
        printWelcome();
        System.out.println("两数之和：" + add(12, 30));
        System.out.println("整数相加：" + add(1, 2, 3));
        System.out.println("小数相加：" + add(1.5, 2.5));
    }

    static void printWelcome() {
        System.out.println("欢迎学习 Java 方法");
    }

    static int add(int a, int b) {
        return a + b;
    }

    static int add(int a, int b, int c) {
        return a + b + c;
    }

    static double add(double a, double b) {
        return a + b;
    }
}
