package com.newton.expensesapi;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @GetMapping
    public List<ExpenseResponse> getAllExpenses(@RequestParam(required = false) Boolean reimbursed){
        if (reimbursed != null){
            return expenseService.findByReimbursed(reimbursed);
        }

        return expenseService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExpenseResponse> getExpenseById(@PathVariable Long id){
        Optional<ExpenseResponse> foundExpense = expenseService.findById(id);

        return foundExpense.map(ResponseEntity::ok).orElseThrow(() -> new ExpenseNotFoundException(id));
    }

    @PostMapping
    public ResponseEntity<ExpenseResponse> createExpense(@Valid @RequestBody CreateExpenseRequest request){
        ExpenseResponse createdExpense = expenseService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdExpense);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ExpenseResponse> updateExpense(@PathVariable Long id, @RequestBody UpdateExpenseRequest request){
        Optional<ExpenseResponse> updatedExpense = expenseService.update(id, request);
        return updatedExpense.map(ResponseEntity::ok).orElseThrow(() -> new ExpenseNotFoundException(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpenseById(@PathVariable Long id){
        if (!expenseService.deleteById(id)){
            throw new ExpenseNotFoundException(id);
        }

        return ResponseEntity.noContent().build();
    }
}
