package com.MasteryHub_ITS.QuizMaker.dto;

import com.MasteryHub_ITS.QuizMaker.enums.Level;
import com.MasteryHub_ITS.QuizMaker.enums.Role;

public record UserDto(
        String name,
        String email,
//        String password,
        Role role,
        Level level
) {}
