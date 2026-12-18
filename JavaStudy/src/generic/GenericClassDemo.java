package generic;

class Box<T> {
    private T value;

    public void set(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }
}

public class GenericClassDemo {
    public static void main(String[] args) {
        Box<String> textBox = new Box<>();
        textBox.set("Java 泛型");
        System.out.println(textBox.get());

        Box<Integer> numberBox = new Box<>();
        numberBox.set(100);
        System.out.println(numberBox.get());
    }
}
