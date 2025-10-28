package ru.minkaidarov.MySecondTestAppSpringBoot.service;

import org.springframework.stereotype.Service;
import ru.minkaidarov.MySecondTestAppSpringBoot.model.Positions;

@Service
public interface AnnualBonusService {
    double calculate(Positions positions, double salary, double bonus, int workDays, int year);
}
