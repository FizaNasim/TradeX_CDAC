package com.backend.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IPOApplicationRequestDTO {

    @NotNull
    private Long ipoId;

    @NotNull
    @Min(1)
    private Integer lots;

}