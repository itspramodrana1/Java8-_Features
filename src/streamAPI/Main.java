package streamAPI;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {

    public static void main(String[] args) {

        Predicate<Integer> p1 = (num) -> num % 2 == 0;
        System.out.println(p1.test(10));

        Function<Integer, Integer> f1 = (num1) -> num1 * num1;
        System.out.println(f1.apply(12));

        Consumer<Integer> c1 = (num) -> System.out.println(num);

        Supplier<Integer> s1 = () -> (int) Math.random();
        System.out.println(s1.get());
    }

}
