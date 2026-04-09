package learning.vengroth.rest_api.controller;

import jakarta.validation.Valid;
import learning.vengroth.rest_api.dto.UserRequestDTO;
import learning.vengroth.rest_api.dto.UserResponseDTO;
import learning.vengroth.rest_api.model.User;
import learning.vengroth.rest_api.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public Page<User> getUsers(Pageable pageable) {
        return userService.getUsers(pageable);
    }

    @GetMapping("/{id}")
    public Optional<User> getUser(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @PostMapping
    public UserResponseDTO createUser(@Valid @RequestBody UserRequestDTO dto) {
        return userService.createUser(dto);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }

    @GetMapping("/email/{email}")
    public User getUserByEmail(@PathVariable String email) {
        return userService.getUserByEmail(email);
    }

    @GetMapping("/name/{name}")
    public List<User> getUsersByName(@PathVariable String name) {
        return userService.getUsersByName(name);
    }

    @GetMapping("/search/{name}")
    public List<User> searchUsersByName(@PathVariable String name) {
        return userService.searchUsersByName(name);
    }

    @GetMapping("/searchIgnoreCase/{name}")
    public List<User> searchUsersByNameContainingIgnoreCase(@PathVariable String name){
        return  userService.searchUsersByNameContainingIgnoreCase(name);
    }
}