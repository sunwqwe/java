package generic;

interface DataProcessor<T> {
    T process(T input);
}

class StringProcessor implements DataProcessor<String> {
    @Override
    public String process(String input) {
        return input.trim().toUpperCase();
    }
}

class IntegerProcessor implements DataProcessor<Integer> {
    @Override
    public Integer process(Integer input) {
        return input * 2;
    }
}

public class GenericInterfaceDemo {
    public static void main(String[] args) {
        DataProcessor<String> textProcessor = new StringProcessor();
        DataProcessor<Integer> numberProcessor = new IntegerProcessor();

        System.out.println(textProcessor.process("  java  "));
        System.out.println(numberProcessor.process(21));
    }
}
