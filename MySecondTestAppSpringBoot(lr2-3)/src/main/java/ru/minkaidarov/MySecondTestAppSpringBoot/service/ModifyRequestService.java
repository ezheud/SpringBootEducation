package ru.minkaidarov.MySecondTestAppSpringBoot.service;

import org.springframework.stereotype.Service;
import ru.minkaidarov.MySecondTestAppSpringBoot.model.Request;

@Service
public interface ModifyRequestService {
    void modify(Request request);
}