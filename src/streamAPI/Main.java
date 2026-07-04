package streamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {

    public static void main(String[] args) {

//        Predicate<Integer> p1 = (num) -> num % 2 == 0;
//        System.out.println(p1.test(10));
//
//        Function<Integer, Integer> f1 = (num1) -> num1 * num1;
//        System.out.println(f1.apply(12));
//
//        Consumer<Integer> c1 = (num) -> System.out.println(num);
//
//        Supplier<Integer> s1 = () -> (int) Math.random();
//        System.out.println(s1.get());


        List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 4, 6, 7, 9, 8));

     //   list.stream().forEach((ele) -> System.out.println(ele));

    //  list.stream().filter((ele) -> ele % 2 == 0).forEach(System.out::println);

        list.stream().filter((ele) -> ele % 2 == 0).map((ele) -> ele * ele).forEach((ele) -> System.out.print(ele +" "));

    }

}
