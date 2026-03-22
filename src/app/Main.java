package app;

import java.util.function.Function;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {


        MathOperation addition = new MathOperation() {
            @Override
            public int operate(int a, int b) {
                return a + b;
            }
        };
        System.out.println("AdditionOperation: " + addition.operate(7, 5));


        StringManipulator toUpper = s -> s.toUpperCase();
        System.out.println("Uppercase: " + toUpper.manipulate("check"));


        Function<String, Integer> counter = StringListProcessor::countUppercase;
        System.out.println("Uppercase count: " + counter.apply("HellO"));


        Supplier<Integer> random = () ->
                RandomNumberGenerator.generateRandomNumber(1, 100);

        System.out.println("Random number: " + random.get());
    }
}
