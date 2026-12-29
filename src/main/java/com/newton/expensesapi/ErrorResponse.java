package com.newton.expensesapi;

import java.util.Map;

public record ErrorResponse(int status, String message, Map<String, String> fieldErrors) {

}
