package ru.minkaidarov.MySecondTestAppSpringBoot.service;

import org.springframework.stereotype.Service;
import ru.minkaidarov.MySecondTestAppSpringBoot.model.Response;

@Service
public interface ModifyResponseService {
    Response modify(Response response);
}
