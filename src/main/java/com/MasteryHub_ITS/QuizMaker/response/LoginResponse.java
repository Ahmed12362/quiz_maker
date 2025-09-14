package com.MasteryHub_ITS.QuizMaker.response;

import com.MasteryHub_ITS.QuizMaker.enums.Role;

public record LoginResponse(
        String token,
        String email,
        Role role,
        long expiresAt
) {}