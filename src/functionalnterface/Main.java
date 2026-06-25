package functionalnterface;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
//
//        Predicate<Integer> p1 = (num) -> {
//
//            if(num % 2 == 0){
//                return true;
//            }else {
//                return false;
//            }
//        };
//        System.out.println(p1.test(10));
//        System.out.println(p1.test(7));

//        Predicate<Integer> p1 = (num) -> num % 2 == 0;
//        System.out.println(p1.test(10));
//        System.out.println(p1.test(7));

//        Predicate<String> s = (str) -> {
//
//            if(str.isEmpty()){
//                return true;
//            }else{
//                return false;
//            }
//        };
//        System.out.println(s.test(""));
//        System.out.println(s.test("Pramod"));


//        Predicate<String> s = (str) -> str.isEmpty();
//        System.out.println(s.test(""));
//        System.out.println(s.test("Pramod"));


                         // FUNCTION
//        Function<String, Integer> f = ( str) -> {
//            return  str.length();
//        };
//        System.out.println( f.apply("Pramod"));
//
//        Function<Integer, Integer> f1 = (numer) -> numer * numer;
//        System.out.println( f1.apply(6));

                     // CONSUMER
        Consumer<String> c = System.out::println;
        c.accept("Pramod");

                      // SUPPLIER
        Supplier<Integer> s = () -> {
            int num = 2;
            return num * num;
        };
        System.out.println(  s.get());



    }
}
