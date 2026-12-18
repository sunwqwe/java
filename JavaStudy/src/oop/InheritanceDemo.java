package oop;

class Animal {
    protected String name;

    Animal(String name) {
        this.name = name;
    }

    void eat() {
        System.out.println(name + " 正在吃东西");
    }
}

class Dog extends Animal {
    Dog(String name) {
        super(name);
    }

    @Override
    void eat() {
        System.out.println(name + " 正在吃狗粮");
    }

    void bark() {
        System.out.println(name + "：汪汪！");
    }
}

public class InheritanceDemo {
    public static void main(String[] args) {
        Dog dog = new Dog("小黑");
        dog.eat();
        dog.bark();
    }
}
