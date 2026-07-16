package FoodMart.fahrur.Service;

import FoodMart.fahrur.Model.User;
import FoodMart.fahrur.Repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UserServiceImp implements UserService  {

    @Autowired
    UserRepository userRepository;

    @Override
    public User create(User user) {
        User result = userRepository.save(user);
        return result;
    }

    @Override
    public User update(int id, User user) {
        User result = findById(id);
        if (result != null) {
            result.setName(user.getName());
            return userRepository.save(result);
        }
        return null;
    }

    @Override
    public Boolean delete(int id) {
        User result = findById(id);
        if (result != null) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public User findById(int id) {
        Optional<User> result = userRepository.findById(id);
        if (result.isPresent()){
            return result.get();
        }
        return null;
    }
}
