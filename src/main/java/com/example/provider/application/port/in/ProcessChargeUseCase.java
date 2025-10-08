package com.example.provider.application.port.in;

import com.example.provider.application.dto.ChargeCommand;
import com.example.provider.application.dto.ChargeResult;

public interface ProcessChargeUseCase {
    ChargeResult process(ChargeCommand command);
}

