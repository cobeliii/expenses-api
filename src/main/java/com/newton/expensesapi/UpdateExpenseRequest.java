package com.newton.expensesapi;

import java.math.BigDecimal;

public record UpdateExpenseRequest(String title, String category, BigDecimal amount, Boolean reimbursed) {

}
