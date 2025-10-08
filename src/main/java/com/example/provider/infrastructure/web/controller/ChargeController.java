package com.example.provider.infrastructure.web.controller;

import com.example.provider.application.dto.ChargeResult;
import com.example.provider.application.port.in.ProcessChargeUseCase;
import com.example.provider.domain.model.ProviderDecision;
import com.example.provider.infrastructure.web.mapper.WebDtoMapper;
import com.example.provider.infrastructure.web.dto.ChargeRequest;
import com.example.provider.infrastructure.web.dto.ChargeResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/provider")
public class ChargeController {

    private final ProcessChargeUseCase useCase;
    private final WebDtoMapper webDtoMapper;


    @PostMapping("/charge")
    public ResponseEntity<ChargeResponse> charge(@Valid @RequestBody ChargeRequest request) {
        ChargeResult result = useCase.process(webDtoMapper.toCommand(request));
        if (result.decision() == ProviderDecision.ERROR) {
            return ResponseEntity.status(500).body(webDtoMapper.toResponse(result));
        }
        return ResponseEntity.ok(webDtoMapper.toResponse(result));
    }
}

