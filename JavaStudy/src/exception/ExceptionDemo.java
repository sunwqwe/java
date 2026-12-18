package exception;

public class ExceptionDemo {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("捕获算术异常：" + e.getMessage());
        } finally {
            System.out.println("finally 通常用于执行必要的收尾操作");
        }

        try {
            int[] numbers = {1, 2, 3};
            System.out.println(numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("数组下标越界：" + e.getClass().getSimpleName());
        }
    }
}
