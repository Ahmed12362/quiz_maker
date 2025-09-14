package com.MasteryHub_ITS.QuizMaker.controller;

import com.MasteryHub_ITS.QuizMaker.dto.UserDto;
import com.MasteryHub_ITS.QuizMaker.dto.UserLoginRequest;
import com.MasteryHub_ITS.QuizMaker.dto.UserRegisterRequest;
import com.MasteryHub_ITS.QuizMaker.response.BaseResponse;
import com.MasteryHub_ITS.QuizMaker.response.LoginResponse;
import com.MasteryHub_ITS.QuizMaker.service.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("${api.prefix}/users")
@RequiredArgsConstructor
public class UserController {

    private final IUserService userService;

    @PostMapping("/register")
    public ResponseEntity<BaseResponse<UserDto>> register(@RequestBody UserRegisterRequest userRegister) {
        UserDto userDto = userService.register(userRegister);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(BaseResponse.success("User registered successfully", userDto));
    }
    @PostMapping("/login")
    public ResponseEntity<BaseResponse<LoginResponse>> login(@RequestBody UserLoginRequest request) {
        LoginResponse loginResponse = userService.login(request);
        return ResponseEntity.ok(BaseResponse.success("Login successful", loginResponse));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<UserDto>> getUserById(@PathVariable Long id) {
        UserDto userDto = userService.findById(id);
        return ResponseEntity.ok(BaseResponse.success("User found", userDto));
    }

    @GetMapping("/email")
    public ResponseEntity<BaseResponse<UserDto>> getUserByEmail(@RequestParam String email) {
        UserDto userDto = userService.findByEmail(email);
        return ResponseEntity.ok(BaseResponse.success("User found", userDto));
    }

    @GetMapping
    public ResponseEntity<BaseResponse<List<UserDto>>> getAllUsers() {
        List<UserDto> users = userService.findAll();

        return ResponseEntity.ok(BaseResponse.success("All users fetched", users));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Void>> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body(BaseResponse.success("User deleted successfully", null));
    }
}
