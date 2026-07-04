package streamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Terminal_Operations {

    public static void main(String[] args) {
        List<String> arr = new ArrayList<>(Arrays.asList("Pramod", "Sonu", "Shankar", "Pankaj"));

        Optional<String> first = arr.stream().findFirst();
        System.out.println(first.get());



        Optional<String> first2 = arr.stream()
                .filter((str) -> str.endsWith("d"))
                .findFirst();
        System.out.println(first2.get());


        boolean first3 = arr.stream()
                .anyMatch((str) -> str.startsWith("P"));
        System.out.println(first3);


        boolean first4 = arr.stream()
                .allMatch((str) -> str.length() > 1);
        System.out.println(first4);


        boolean first5 = arr.stream()
                .noneMatch((str) -> str.startsWith("Z"));
        System.out.println(first4);


        List<String> brr = new ArrayList<>(Arrays.asList("Pramod", "Sonu", "Priyanka", "Shankar", "Pankaj", "Nikku", "Molu", "Raj"));

        brr.parallelStream()
                .filter((str) -> str.startsWith("P"))
                .forEach((name) -> System.out.print(name + " "));
    }


}
