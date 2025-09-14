package com.MasteryHub_ITS.QuizMaker.dto;

import com.MasteryHub_ITS.QuizMaker.enums.Level;

public record UserRegisterRequest(
        String name,
        String email,
        String password,
        Level level) {
}
