package com.newton.expensesapi;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CreateExpenseRequest(@NotBlank(message = "Title must not be blank") String title,
                                   String category,
                                   @NotNull(message = "Amount must not be blank") @DecimalMin(value = "0.01") BigDecimal amount) {

}
