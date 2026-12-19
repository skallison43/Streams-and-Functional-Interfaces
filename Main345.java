package functional_Inteface_andLambda;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main345 {
    static void main(String[] args) {
        Predicate<Integer> isEven = x -> x % 2 == 0;
        System.out.println(isEven.test(18));
        System.out.println(isEven.test(17));

        Function<String, Integer> getLength = s -> s.length();
        System.out.println(getLength.apply("тест"));

        Consumer<String> printSt = st -> System.out.println(st);
        printSt.accept("task5");
    }
}
