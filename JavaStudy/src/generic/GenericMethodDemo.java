package generic;

public class GenericMethodDemo {
    static <T> void printData(T data) {
        System.out.println("数据：" + data);
    }

    static <T> T first(T[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("数组不能为空");
        }
        return values[0];
    }

    public static void main(String[] args) {
        printData("Hello");
        printData(123);
        String[] names = {"张三", "李四"};
        System.out.println("第一个元素：" + first(names));
    }
}
