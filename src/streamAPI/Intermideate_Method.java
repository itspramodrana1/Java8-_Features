package streamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Intermideate_Method {

    public static void main(String[] args) {
        List<Integer> arr  = new ArrayList<>(Arrays.asList(1, 8, 4, 0, 3, 9, 5));

        arr.stream()
                .sorted()
                .forEach((ele) -> System.out.print(ele + " "));



    }
}
