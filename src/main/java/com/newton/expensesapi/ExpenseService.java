package com.newton.expensesapi;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ExpenseService {
    private final ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    private ExpenseResponse toResponse(Expense expense){
        return new ExpenseResponse(expense.getId(),
                expense.getTitle(),
                expense.getCategory(),
                expense.getAmount(),
                expense.isReimbursed());
    }

    public List<ExpenseResponse> findAll(){
        return expenseRepository
                .findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public Optional<ExpenseResponse> findById(Long id){
        return expenseRepository
                .findById(id)
                .map(this::toResponse);
    }

    public ExpenseResponse create(CreateExpenseRequest request){
        Expense createdExpense = new Expense(request.title(), request.category(), request.amount(), false);
        Expense savedExpense = expenseRepository.save(createdExpense);

        return toResponse(savedExpense);
    }

    public Optional<ExpenseResponse> update(Long id, UpdateExpenseRequest request){
        Optional<Expense> foundExpense = expenseRepository.findById(id);

        if (foundExpense.isEmpty()){
            return Optional.empty();
        }
        Expense expenseToUpdate = foundExpense.get();

        if (request.title() != null){
            expenseToUpdate.setTitle(request.title());
        }

        if (request.category() != null){
            expenseToUpdate.setCategory(request.category());
        }

        if (request.amount() != null){
            expenseToUpdate.setAmount(request.amount());
        }

        if (request.reimbursed() != null){
            expenseToUpdate.setReimbursed(request.reimbursed());
        }

        Expense savedExpense = expenseRepository.save(expenseToUpdate);

        return Optional.of(toResponse(savedExpense));
    }

    public boolean deleteById(Long id){
        if (!expenseRepository.existsById(id)){
            return false;
        }

        expenseRepository.deleteById(id);

        return true;
    }

    public List<ExpenseResponse> findByReimbursed(boolean reimbursed){
        return expenseRepository
                .findAllByReimbursed(reimbursed)
                .stream()
                .map(this::toResponse)
                .toList();
    }
}
