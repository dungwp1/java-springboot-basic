package com.shopping_cart.dungwp_shop.controller;

import com.shopping_cart.dungwp_shop.dto.request.UserRequestDTO;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @PostMapping(value = "/", headers = "apiKey")
    public UserRequestDTO addUser(@RequestBody UserRequestDTO userDTO) {
        return new UserRequestDTO(userDTO.getFirstName(), userDTO.getLastName(), userDTO.getPhone(), userDTO.getEmail());
    }

    @PatchMapping("/{userId}")
    public String updateUser(@PathVariable int userId, @RequestParam boolean status) {
        System.out.println("update user status:" + status);
        return "Updated user";
    }
}
