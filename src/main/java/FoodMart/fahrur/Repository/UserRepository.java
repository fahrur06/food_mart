package FoodMart.fahrur.Repository;

import FoodMart.fahrur.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository <User,Integer> {
}
