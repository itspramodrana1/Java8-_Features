package streamAPICodingQA;

import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Question1 {
    public static void main(String[] args) {

        /*
                                         // QUESTION 1
        Given an list of integers, remove duplicates and sort them in descending order.

        List<Integer> list = new ArrayList<>(Arrays.asList(5, 3, 1, 3, 2, 5, 4))
         */

//        List<Integer> list = new ArrayList<>(Arrays.asList(5, 3, 1, 3, 2, 5, 4));
//
//        List<Integer> arr = list.stream()
//                .distinct()
//                .sorted(Comparator.reverseOrder())
//                .collect(Collectors.toList());
//
//        for(var brr : arr){
//            System.out.print(brr + " ");
//        }


                                 // Question 2
        /*
        From a list of integers, find all the odd numbers and return their squares.

         */

//        List<Integer> list1 = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
//
//        List<Integer> arr = list1.stream()
//                .filter((ele) -> ele % 2 != 0)
//                .map((ele) -> ele * ele)
//                .collect(Collectors.toList());
//
//        for(var brr : arr){
//              System.out.print(brr + " ");
//          }


                            // Question 3
        /*
        We have a List of Integers. Get 2nd and 3rd elements from it and return them in a List.

         */

//        List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
//
//        List<Integer> arr = list.stream()
//                .skip(1)
//                .limit(2)
//                .collect(Collectors.toList());
//        System.out.println(arr);


                               // Question 4
        /*
        we have a List of Integers. Find the Second highest number in a list.

         */

//        List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 7, 9));
//
//        Optional<Integer> arr = list.stream()
//                .distinct()
//                .sorted(Comparator.reverseOrder())
//                .skip(1)
//                .findFirst();
//
//
//       if(arr.isPresent()){
//           System.out.println(arr.get());
//       }


                                // Question 5
         /*
              Question 4
              You have a list of Integers. Divide numbers into even and Odd.

          */
//        List<Integer> num = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
//
//        Map<Boolean, List<Integer>> collect = num.stream()
//                .collect(Collectors.partitioningBy(ele -> ele % 2 == 0));
//
//        System.out.println(collect);


                         // Question 6
        /*
        You have a List of Strings. Find the Longest string in a list

         */

//        List<String> arr = new ArrayList<>(Arrays.asList("Java", "SpringBoot", "API"));
//
//        Optional<String> max = arr.stream()
//                .max(Comparator.comparing(ele -> ele.length()));
//
//        if(max.isPresent()){
//            System.out.println(max.get());
//        }


                                // Question 10
        /*
        From a list of Integer, find the frequency of each element in a list
         */

//        List<Integer> list = Arrays.asList(3, 2, 4, 4, 1, 2, 1, 1, 1, 5, 6, 5);
//
//        Map<Integer, Long> result = list.stream()
//                .collect(Collectors.groupingBy(ele -> ele,
//                        Collectors.counting()));
//
//        System.out.println(result);




    }
}
