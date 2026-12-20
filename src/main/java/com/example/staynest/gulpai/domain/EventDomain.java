package com.example.staynest.gulpai.domain;


import com.example.staynest.gulpai.enums.MessageType;
import com.example.staynest.gulpai.validation.Validation;

public record EventDomain<T>(
        MessageType type,
        T data
) {

    public EventDomain {
        String className = this.getClass().getSimpleName();
        Validation.validate(type, "type", className);
        Validation.validate(data, "data", className);

    }
}