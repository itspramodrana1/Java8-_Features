package lambdaExpression;

public class Main2 {

    public static void main(String[] args) {

        Greeting g = () -> System.out.println("Hello Good Morning");
         g.greet();

        Task t = () -> {
            System.out.println("Task 1 Execute ");
            System.out.println("Task 2 Execute ");
        };
        t.execut();

        Square s = num -> num * num;
      //  int s1 = s.suare(10);
        System.out.println(s.suare(10));

        Calculator c = (a, b) -> {
            int result = a + b;
            System.out.println("Result : "+ result);
            return result;
        };
        c.add(10, 20);

    }
}
