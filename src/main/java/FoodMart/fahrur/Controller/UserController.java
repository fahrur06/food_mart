package FoodMart.fahrur.Controller;

import FoodMart.fahrur.DTO.UserDTO;
import FoodMart.fahrur.Model.User;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @PostMapping("/create")
    public User create(@RequestBody UserDTO request){
        return null;
    }

    @PutMapping("/update/{id}")
    public User update(@PathVariable int id, @RequestBody UserDTO req){
        return null;
    }

    @GetMapping("/all")
    public List<User> findALL(){
        return null;
    }

    @DeleteMapping("/delete/{id}")
    public Boolean delete (@PathVariable int id){
        return null;
    }
}
