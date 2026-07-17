package FoodMart.fahrur.Repository;

import FoodMart.fahrur.DTO.UserDTO;
import FoodMart.fahrur.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository <User,Integer> {
    List<User> findByNameContainingIgnoreCase(UserDTO name);
}
