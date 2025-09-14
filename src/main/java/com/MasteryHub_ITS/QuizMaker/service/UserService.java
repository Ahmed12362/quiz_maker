package com.MasteryHub_ITS.QuizMaker.service;

import com.MasteryHub_ITS.QuizMaker.dto.UserDto;
import com.MasteryHub_ITS.QuizMaker.dto.UserLoginRequest;
import com.MasteryHub_ITS.QuizMaker.dto.UserRegisterRequest;
import com.MasteryHub_ITS.QuizMaker.enums.Role;
import com.MasteryHub_ITS.QuizMaker.exception.AlreadyExists;
import com.MasteryHub_ITS.QuizMaker.exception.ResourceNotFound;
import com.MasteryHub_ITS.QuizMaker.jwt.JwtUtil;
import com.MasteryHub_ITS.QuizMaker.model.User;
import com.MasteryHub_ITS.QuizMaker.repository.UserRepository;
import com.MasteryHub_ITS.QuizMaker.response.LoginResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService {


    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @Override
    public UserDto register(UserRegisterRequest userRegister) {
        if (userRepository.findByEmail(userRegister.email()).isPresent()) {
            throw new AlreadyExists("Email already exists");
        }

        User user = new User();
        user.setName(userRegister.name());
        user.setEmail(userRegister.email());
        user.setPassword(passwordEncoder.encode(userRegister.password()));
        user.setRole(Role.STUDENT); // ثابت لحد ما تعمل logic مختلف
        user.setLevel(userRegister.level());

        User savedUser = userRepository.save(user);
        return convertToUserDto(savedUser);
    }

    @Override
    public UserDto findById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("User with id: " + id + " not found"));
        return convertToUserDto(user);
    }

    @Override
    public UserDto findByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFound("User with email: " + email + " not found"));
        return convertToUserDto(user);
    }

    @Override
    public List<UserDto> findAll() {
        return userRepository.findAll()
                .stream()
                .map(this::convertToUserDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFound("User with id: " + id + " not found");
        }
        userRepository.deleteById(id);
    }

    @Override
    public LoginResponse login(UserLoginRequest userLogin) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                userLogin.email(),
                userLogin.password()
        ));

        User user = userRepository.findByEmail(userLogin.email())
                .orElseThrow(() -> new ResourceNotFound("User not found"));

        String token = jwtUtil.generateToken(user);
        long expiresAt = System.currentTimeMillis() + 36_000_000;

        return new LoginResponse(
                token,
                user.getEmail(),
                user.getRole(),
                expiresAt
        );
    }

    private UserDto convertToUserDto(User user) {
        return new UserDto(
                user.getName(),
                user.getEmail(),
                user.getRole(),
                user.getLevel()
        );
    }
}
