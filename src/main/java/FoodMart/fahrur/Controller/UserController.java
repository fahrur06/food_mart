package FoodMart.fahrur.Controller;

import FoodMart.fahrur.DTO.ResponceUserDTO;
import FoodMart.fahrur.DTO.UserDTO;
import FoodMart.fahrur.Model.User;
import FoodMart.fahrur.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/create")
    public User create(@RequestBody UserDTO request) {
        User user = new User();
        user.setName(request.getName());
        return userService.create(user);
    }

    @PutMapping("/update/{id}")
    public ResponceUserDTO update(@PathVariable int id, @RequestBody UserDTO req) {
        User user = new User();
        user.setName(req.getName());
        return userService.update(id, user);
    }

    @GetMapping("/all")
    public List<User> findALL() {
        return userService.findAll();
    }
    @GetMapping("/filterByName")
    public List<User> filterByName(@RequestBody UserDTO req) {
        return userService.filterByName(req);
    }

    @GetMapping("/findByNameQuery")
    public List<User> findByNameQuery(@RequestBody UserDTO req) {
        return userService.findByNameQuery(req);
    }

    @DeleteMapping("/delete/{id}")
    public Boolean delete(@PathVariable int id) {
        return userService.delete(id);
    }
}
