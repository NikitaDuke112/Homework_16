package app;

import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Function;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        // 1 && 2
        MathOperation mathOperation = new MathOperation() {

            @Override
            public int operation(int a, int b) {
                return a + b;
            }
        };

        System.out.println("Test #1,2: " + mathOperation.operation(1, 2));

        // 3
        StringManipulator manipulator = s -> s.toUpperCase();
        String result = manipulator.manipulate("Hello Nikita");
        System.out.println("Test 3: " + result);

        // 4 && 5
        Function<String, Integer> counter = StringListProcessor::countUppercase;
        String str = "Hello World";
        int result1 = counter.apply(str);
        System.out.println("Test 4,5: " + result1);

        // 6
        Supplier<Integer> randomSupplier = () -> RandomNumberGenerator.generateRandomNumber(1, 100);
        int result2 = randomSupplier.get();
        System.out.println("Test 6: " + result2);
    }
}
