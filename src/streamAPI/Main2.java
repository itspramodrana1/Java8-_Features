package streamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Main2 {

    public static void main(String[] args) {

        List<User> employee = new ArrayList<>(Arrays.asList(new User(1, "Pramod", "Tech"),
                new User(2, "Sonu", "HR"),
                new User(3, "Shankar", "Markating"),
                new User(4, "Pankaj", "Tech"),
                new User(6, "Dhiraj", "Bussiness")));

//        employee.stream().filter((emp) -> emp.getDepartment().equals("Tech"))
//                                        .map((name) -> name.getName())
//                                        .forEach(System.out::println);


//       List<String> name1 =  employee.stream().filter((emp) -> emp.getDepartment().equals("Tech"))
//                .map((name) -> name.getName())
//                .collect(Collectors.toList());
//
//       for(var name2 :  name1){
//           System.out.print(name2 + " ");
//       }


//        Function<User, Integer> f1 = (user) -> user.getId();
//        Function<User, String> f2 = (user) -> user.getName();
//       Map<Integer, String> employeeMap = employee.stream().collect(Collectors.toMap(f1, f2));
//        System.out.println(employeeMap + " ");




    }
}
