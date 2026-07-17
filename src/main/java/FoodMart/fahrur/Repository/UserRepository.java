package FoodMart.fahrur.Repository;

import FoodMart.fahrur.DTO.UserDTO;
import FoodMart.fahrur.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UserRepository extends JpaRepository <User,Integer> {

    @Query(value = " SELECT * FROM users WHERE LOWER(name) LIKE LOWER(CONCAT('%', :name, '%')) ", nativeQuery = true)
    List<User> findByNameQuery(@Param("name") String name);

}
