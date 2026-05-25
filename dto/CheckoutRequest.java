package com.example.ss10_bai5.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CheckoutRequest {

    @NotBlank
    private String orderCode;

    @NotNull
    @Positive
    private Double amount;
}