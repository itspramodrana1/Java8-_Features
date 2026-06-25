package lambdaExpression;

public class Main {
    public static void main(String[] args) {

                     // First Way to implement the Functional Interface

      //  Vehicle v = new Vehicle();
      //  v.start();

//        Vehicle v = new Bike();
//        v.start();
//        Vehicle v1 = new Car();
//        v1.start();


                        // Second Way implement the Functional interface using
                       //  lambda Anynmous Class
//        Vehicle v = new Vehicle() {
//            @Override
//            public void start() {
//                System.out.println("Bike Engine Started using Lambda Expression");
//            }
//        };
//        v.start();
//        Vehicle v1 = new Vehicle() {
//            @Override
//            public void start() {
//                System.out.println("Car Engine Stared using Lambda Expression");
//            }
//        };
//        v1.start();


           // Third way to implement the functional interface
        Vehicle v = () -> System.out.println("Bike Engine Started using Lambda Expression 1");
        v.start();

        Vehicle v1 = () ->  {
                System.out.println("Car Engine Stared using Lambda Expression 2");
        };
        v1.start();

    }
}
