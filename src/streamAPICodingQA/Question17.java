package streamAPICodingQA;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Question17 {
    public static void main(String[] args) {

        /*
        Q17) You have a List of Lists. Convert it into a single List with all the elements.
             Remove duplicates if any.

                 List<List<Integer>> listOfLists = Arrays.asList(
                    Arrays.asList(1, 2, 3, 4),
                    Arrays.asList(3, 4, 5, 6),
                    Arrays.asList(7, 8, 1, 2),
                    Arrays.asList(9, 10, 5, 6),
                    Arrays.asList(11, 12, 7, 8)
                                              );
         */

        List<List<Integer>> listOfLists = Arrays.asList(
                Arrays.asList(1, 2, 3, 4),
                Arrays.asList(3, 4, 5, 6),
                Arrays.asList(7, 8, 1, 2),
                Arrays.asList(9, 10, 5, 6),
                Arrays.asList(11, 12, 7, 8)
        );

        List<Integer> result = listOfLists.stream()
                .flatMap(innerList -> innerList.stream())
                .distinct()
                .collect(Collectors.toList());
        System.out.println(result);


    }
}
