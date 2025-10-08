package com.example.provider.application.dto;

import java.math.BigDecimal;

public record ChargeCommand(
        String transactionId,
        BigDecimal amount,
        String currency,
        String userId
) {}

