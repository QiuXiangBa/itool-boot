package cn.org.itool.ws.service.impl;

import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;


@Service
@Validated
public class ValidationService {

    public void validate(@Valid Object object) {
        // 仅用于验证参数，逻辑不需要实现
    }
}

