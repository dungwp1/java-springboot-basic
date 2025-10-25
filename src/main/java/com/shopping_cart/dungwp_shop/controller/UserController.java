package com.shopping_cart.dungwp_shop.controller;

import com.shopping_cart.dungwp_shop.dto.request.UserRequestDTO;
import com.shopping_cart.dungwp_shop.dto.response.ResponseData;
import com.shopping_cart.dungwp_shop.dto.response.ResponseSuccess;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @PostMapping(value = "/", headers = "apiKey")
    public ResponseData<UserRequestDTO> addUser(@Valid @RequestBody UserRequestDTO userDTO) {
        System.out.println("Adding user: " + userDTO.getFirstName() + " " + userDTO.getLastName());
        return new ResponseData<>(HttpStatus.CREATED.value(), "Added User", new UserRequestDTO(userDTO.getFirstName(), userDTO.getLastName(), userDTO.getPhone(), userDTO.getEmail(), userDTO.getDateOfBirth()));
    }

    @PatchMapping("/{userId}")
    public ResponseSuccess updateUser(@PathVariable int userId, @RequestParam boolean status) {
        System.out.println("update user status:" + status);
        return new ResponseSuccess(HttpStatus.OK, "Updated User Successfully");
    }
}
