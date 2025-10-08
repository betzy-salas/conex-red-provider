package com.example.provider.infrastructure.web.mapper;

import com.example.provider.application.dto.ChargeCommand;
import com.example.provider.application.dto.ChargeResult;
import com.example.provider.domain.model.ProviderDecision;
import com.example.provider.infrastructure.web.dto.ChargeRequest;
import com.example.provider.infrastructure.web.dto.ChargeResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface WebDtoMapper {

    ChargeCommand toCommand(ChargeRequest req);

    @Mapping(target = "providerStatus", source = "decision")
    ChargeResponse toResponse(ChargeResult res);

    default String map(ProviderDecision decision) {
        return (decision == ProviderDecision.APPROVED) ? "APPROVED" : "ERROR";
    }
}

