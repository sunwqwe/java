package exception;

class AgeException extends Exception {
    public AgeException(String message) {
        super(message);
    }
}

public class CustomExceptionDemo {
    static void register(int age) throws AgeException {
        if (age < 18) {
            throw new AgeException("年龄必须满 18 岁");
        }
        System.out.println("注册成功");
    }

    public static void main(String[] args) {
        try {
            register(16);
        } catch (AgeException e) {
            System.out.println("注册失败：" + e.getMessage());
        }
    }
}
