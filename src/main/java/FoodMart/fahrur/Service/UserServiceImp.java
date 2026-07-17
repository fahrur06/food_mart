package FoodMart.fahrur.Service;

import FoodMart.fahrur.DTO.ResponceUserDTO;
import FoodMart.fahrur.DTO.UserDTO;
import FoodMart.fahrur.Model.User;
import FoodMart.fahrur.Repository.UserRepository;
import jakarta.transaction.Transactional;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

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
    public ResponceUserDTO update(int id, User user) {
        User result = findById(id);
        ResponceUserDTO responceUserDTO = new ResponceUserDTO();
        if (result != null) {
            result.setName(user.getName());
            userRepository.save(result);
            responceUserDTO.setId(user.getId());
            responceUserDTO.setName(user.getName());
            responceUserDTO.setMessage("Data berhasih diubah");
            return responceUserDTO;
        }
        responceUserDTO.setMessage("Maaf data tidak ditemukan");
        return (responceUserDTO);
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
    public List<User> filterByName(UserDTO req) {
        List<User> users = userRepository.findAll();
        String name= req.getName();
        List<String> names = users.stream()
                .map(User::getName)
                .toList();
        if (names == null){
            return null;
        }else {
            List<User> filteredUsers = users.stream()
                    .filter(user -> user.getName().contains(name))
                    .toList();
            return filteredUsers;
        }
    }

    @Override
    public List<User> findByNameQuery(UserDTO req) {
        List<User> users = userRepository.findByNameQuery(req.getName());
        return users;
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
