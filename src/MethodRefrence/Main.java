package MethodRefrence;

public class Main {

    public static void main(String[] args) {

                 // STATIC METHOD REFERENCE

//        Calculator c = (a, b) -> {
//            return  a + b;
//        };
//        System.out.println(c.calculate(10, 20));

//        Calculator c1 = (a, b) -> {
//            return MathodOperations.add(a, b);
//        };
//        System.out.println(c1.calculate(10, 20));
//
//        Calculator c2 = MathodOperations::add;
//        System.out.println(c2.calculate(1,3));


//        Calculator c3 = (num1, num2) -> {
//            return MathodOperations.product(num1, num2);
//        };
//        System.out.println(c3.calculate(10,20));
//
//        Calculator c4 = MathodOperations::product;
//        System.out.println( c4.calculate(20,20));

                        // INSTANCE METHOD REFERENCE
                        // (of Particular Object)y
//        MathodOperations m1 = new MathodOperations();
//
//        Validator v = (a) -> {
//            return m1.isPositive(a);
//        };
//        System.out.println( v.validate(10));
//
//        Validator v1 = m1::isPositive;
//        System.out.println(v1.validate(-7));


                       // INSTANCE METHOD REFERENCE
                      // (of Arbitery Object)

//        StringOperations s = (str) -> {
//            return str.length();
//        };
//        System.out.println(s.operate("Pramod"));
//
//        StringOperations s1 = String::length;
//        System.out.println(s1.operate("Rana"));
//
//
//        StringOperations s3 = (str) ->{
//            return str.hashCode();
//        };
//        System.out.println(s3.operate("Pramod"));
//
//        StringOperations s5 = String::hashCode;
//        System.out.println(s5.operate("Pramod"));


        Creator<User> u1 = (str) ->{
            return new User(str);
        };
        User u2 = u1.create("Pramod");
        System.out.println(u2.name);

        Creator<User> u3 = User::new;
        User u4 = u3.create("Rana");
        System.out.println(u4.name);


    }
}
