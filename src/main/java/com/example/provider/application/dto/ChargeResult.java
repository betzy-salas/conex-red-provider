package com.example.provider.application.dto;

import com.example.provider.domain.model.ProviderDecision;

public record ChargeResult(
        ProviderDecision decision,
        String message
) {}

