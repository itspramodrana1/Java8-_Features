package OptionalClass;

import java.util.Optional;

public class Main {
    public static void main(String[] args) {

        UserService userService = new UserService();

       Optional<User> optionalUser =  userService.getUser(2);

//       if(optionalUser.isPresent()){
//           User user  = optionalUser.get();
//           System.out.println("Name : "+ user.getName() +" "+ "Id : "+ user.getId());
//       }

      // optionalUser.ifPresent(user -> System.out.println("Name : "+ user.getName() +" "+ "Id : "+ user.getId()));


//       User user = optionalUser.orElse( new User(-1, "Default"));
//        System.out.println("Name : "+ user.getName() +" "+ "Id : "+ user.getId());

//        User user = optionalUser.orElseGet(() -> new User(-1, "Default"));
//        System.out.println("Name : "+ user.getName() +" "+ "Id : "+ user.getId());

        User user = optionalUser.orElseThrow(() -> new RuntimeException("User not Found"));
        System.out.println("Name : "+ user.getName() +" "+ "Id : "+ user.getId());
    }
}
