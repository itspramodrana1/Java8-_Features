package OptionalClass;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class UserService {

    public Optional<User> getUser(int id){
        List<User> arr = Arrays.asList(new User(1, "Pramod"), new User(2, "Sonu"), new User(3, "Rahul") );

        for(var user : arr){
            if(user.getId() == id){
                return Optional.of(user);
            }

        }
        return Optional.empty();
    }
}
