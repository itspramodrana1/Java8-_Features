package streamAPICodingQA;

import java.util.*;
import java.util.stream.Collectors;

public class Employee {

    private String name;
    private  String department;
    private int Salary;


    public Employee(String name, String department, int salary) {
        this.name = name;
        this.department = department;
        Salary = salary;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public int getSalary() {
        return Salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", Salary=" + Salary +
                '}';
    }

    public static void main(String[] args) {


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


                               // Question 7
        /*
        Q7) From a list of employees, find the first employee whose salary is greater than 50000.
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

//        Optional<Employee> result = employees.stream()
//                .filter(ele -> ele.getSalary() > 50000)
//                .findFirst();
//
//        if(result.isPresent()){
//            System.out.println(result.get());
//        }

                                   // Question 8
        /*
        From a list of employees, Find top 2 highest paid employees

         */

//        List<Employee> result = employees.stream()
//                .sorted(Comparator.comparingInt(emp -> -1 * emp.getSalary()))
//                .limit(2)
//                .collect(Collectors.toList());
//
//        System.out.println(result);


                                       // Question 9
        /*
        From a list of employees, Sort employees by salary, then by name

         */

//        List<Employee> result = employees.stream()
//                .sorted((emp1, emp2) -> {
//                    if (emp1.getSalary() > emp2.getSalary()) {
//                        return 1;
//                    } else if (emp1.getSalary() < emp2.getSalary()) {
//                        return -1;
//                    } else {
//                        return emp1.getName().compareTo(emp2.getName());
//                    }
//                })
//                .collect(Collectors.toList());
//
//        System.out.println("\n "+ result);



                         // Question - 11
        /*
        Given a list of employees, count how many employees are in each department

         */

//        Map<String, Long> result = employees.stream()
//                .collect(Collectors.groupingBy(Employee::getDepartment,
//                        Collectors.counting()));
//        System.out.println(result);


                                // Question 13
        /*
        Given a list of employees, Find the average salary of employees in each department

         */

//        Map<String, Double> result = employees.stream()
//                .collect(Collectors.groupingBy(emp -> emp.getDepartment(),
//                        Collectors.averagingInt(emp -> emp.getSalary())));
//
//        System.out.println(result);


                                  // Question 14
        /*
        Given a list of employees, Find the highest paid employee in each department.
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
//        Map<String, Optional<Employee>> result = employees.stream()
//                .collect(Collectors.groupingBy(emp -> emp.getDepartment(),
//                        Collectors.maxBy(Comparator.comparingInt(emp -> emp.getSalary()))));
//
//        System.out.println(result);




                                    // Question 15
         /*
        Given a list of employees,Convert the list into a comma-separated string of Employees names.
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

        String result = employees.stream()
                .map(emp -> emp.getName())
                .collect(Collectors.joining(","));
        System.out.println(result);

    }
}
