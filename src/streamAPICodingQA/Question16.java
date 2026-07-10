package streamAPICodingQA;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Question16 {
    public static void main(String[] args) {

                                 // Question 16
       /*
       Given two lists, Find common elements between them
           List<Integer> list1 = Arrays.asList(1, 2, 3, 4);
        List<Integer> list2 = Arrays.asList(3, 4, 5, 6);
        */

        List<Integer> list1 = Arrays.asList(1, 2, 3, 4);
        List<Integer> list2 = Arrays.asList(3, 4, 5, 6);

                      // Method 1
//        List<Integer> result = list2.stream()
//                .filter(ele -> list1.contains(ele))
//                .collect(Collectors.toList());
//        System.out.println(result);

               // Method 2
        Set<Integer> set = new HashSet<>(list1);
        list2.stream()
                .filter(ele -> set.contains(ele))
                .collect(Collectors.toList())
                .forEach(ele -> System.out.print(ele+" "));


    }

}
