package oop;

public class InnerClassDemo {
    private final String outerName = "外部类";

    class MemberInner {
        void show() {
            System.out.println("成员内部类访问：" + outerName);
        }
    }

    static class StaticNested {
        void show() {
            System.out.println("静态内部类可以独立创建");
        }
    }

    public static void main(String[] args) {
        InnerClassDemo outer = new InnerClassDemo();
        InnerClassDemo.MemberInner inner = outer.new MemberInner();
        inner.show();

        StaticNested nested = new StaticNested();
        nested.show();

        Runnable task = new Runnable() {
            @Override
            public void run() {
                System.out.println("匿名内部类执行任务");
            }
        };
        task.run();
    }
}
