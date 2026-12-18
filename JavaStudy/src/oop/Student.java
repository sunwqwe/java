package oop;

public class Student {
    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        setAge(age);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("年龄不合法");
        }
        this.age = age;
    }

    public void introduce() {
        System.out.println("我叫 " + name + "，今年 " + age + " 岁。");
    }

    public static void main(String[] args) {
        Student student = new Student("张三", 20);
        student.introduce();
        student.setAge(21);
        System.out.println("修改后的年龄：" + student.getAge());
    }
}
