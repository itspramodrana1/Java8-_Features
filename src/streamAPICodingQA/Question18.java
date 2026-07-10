package streamAPICodingQA;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Question18 {
    public static void main(String[] args) {

                                    // Question 18
         /*
        Given a list of employees,Print all employee names. Their order dosen't
        matter but the operation should be very fast.
                     List<Employee> employees = new ArrayList<>(Arrays.asList(
                new Employee("Abhishek", "IT", 50000),
                new Employee("Ankit", "IT", 70000),
                new Employee("Rahul", "HR", 40000),
                new Employee("Tina", "HR", 45000),
                new Employee("Esha", "Finance", 60000),
                new Employee("Naman", "Finance", 55000),
                new Employee("Sachit", "IT", 80000),
                new Employee("Pushp", "Marketing", 50000),
                new Employee("Sumit", "Marketing", 52000)
        ));
         */
        List<Employee> employees = new ArrayList<>(Arrays.asList(
                new Employee("Abhishek", "IT", 50000),
                new Employee("Ankit", "IT", 70000),
                new Employee("Rahul", "HR", 40000),
                new Employee("Tina", "HR", 45000),
                new Employee("Esha", "Finance", 60000),
                new Employee("Naman", "Finance", 55000),
                new Employee("Sachit", "IT", 80000),
                new Employee("Pushp", "Marketing", 50000),
                new Employee("Sumit", "Marketing", 52000)));

//        employees.parallelStream()
//                .map(emp -> emp.getName())
//                .forEach(System.out::println);


        /*
                            // Question 19
                            In below given code, find the error.

                            List<Integer> list = new ArrayList<>();
                            IntStream.range(1, 1000)
                            .parallel()
                            .forEach(elem -> list.add(elem));
         */
               List<Integer> list = new ArrayList<>();
               IntStream.range(1, 1000)
               .parallel()
               .forEach(elem -> list.add(elem));            



    }
}
