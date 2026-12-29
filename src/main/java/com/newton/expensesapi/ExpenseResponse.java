package com.newton.expensesapi;

import java.math.BigDecimal;

public record ExpenseResponse(Long id,
                              String title,
                              String category,
                              BigDecimal amount,
                              boolean reimbursed) {

}
