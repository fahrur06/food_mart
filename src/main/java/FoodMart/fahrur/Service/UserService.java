package FoodMart.fahrur.Service;

import FoodMart.fahrur.DTO.ResponceUserDTO;
import FoodMart.fahrur.DTO.UserDTO;
import FoodMart.fahrur.Model.User;

import java.util.List;

public interface UserService {

    User create(User user);
    ResponceUserDTO update(int id, User user);
    Boolean delete(int id);
    List <User> findAll();
    List <User> filterByName(UserDTO name);
    List <User> findByNameQuery(UserDTO name);
    User findById (int id);
}
