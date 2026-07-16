package FoodMart.fahrur.Service;

import FoodMart.fahrur.Model.User;

import java.util.List;

public interface UserService {

    User create(User user);
    User update(int id, User user);
    Boolean delete(int id);
    List <User> findAll();
    User findById (int id);

}
