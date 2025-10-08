package com.example.provider.infrastructure.service;

import com.example.provider.application.dto.ChargeCommand;
import com.example.provider.application.dto.ChargeResult;
import com.example.provider.application.port.in.ProcessChargeUseCase;
import com.example.provider.domain.model.ProviderDecision;
import com.example.provider.shared.util.RandomSource;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProcessChargeService implements ProcessChargeUseCase {

    @Value("${app.failure-rate}")
    private double failureRate;

    private final RandomSource random;

    @Override
    public ChargeResult process(ChargeCommand cmd) {
        boolean fail = random.nextDouble() < failureRate;
        return fail
                ? new ChargeResult(ProviderDecision.ERROR, "ERROR: simulated provider failure")
                : new ChargeResult(ProviderDecision.APPROVED, "APPROVED");
    }
}

