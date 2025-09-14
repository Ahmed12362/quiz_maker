package com.MasteryHub_ITS.QuizMaker.service;

import com.MasteryHub_ITS.QuizMaker.dto.UserDto;
import com.MasteryHub_ITS.QuizMaker.dto.UserLoginRequest;
import com.MasteryHub_ITS.QuizMaker.dto.UserRegisterRequest;
import com.MasteryHub_ITS.QuizMaker.response.LoginResponse;

import java.util.List;

public interface IUserService {
        UserDto register(UserRegisterRequest userRegister);
        UserDto findById(Long id);
        UserDto findByEmail(String email);
        List<UserDto> findAll();
        void deleteUser(Long id);
        LoginResponse login(UserLoginRequest userLogin);
}
