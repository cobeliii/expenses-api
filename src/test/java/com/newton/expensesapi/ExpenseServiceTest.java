package com.newton.expensesapi;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ExpenseServiceTest {

    @Mock
    private ExpenseRepository expenseRepository;

    @InjectMocks
    private ExpenseService expenseService;

    @Test
    void create_savesAndReturnsExpenseResponseWithReimbursedFalse() {
        CreateExpenseRequest request = new CreateExpenseRequest("Random Title",
                "Random category",
                new BigDecimal("100.00"));
        Expense savedExpense = new Expense(request.title(),
                request.category(),
                request.amount(),
                false);

        when(expenseRepository.save(any(Expense.class))).thenReturn(savedExpense);

        ExpenseResponse response = expenseService.create(request);

        assertThat(response.amount()).isEqualByComparingTo("100.00");
        assertThat(response.title()).isEqualTo("Random Title");
        assertThat(response.category()).isEqualTo("Random category");
        assertThat(response.reimbursed()).isFalse();

        verify(expenseRepository).save(any(Expense.class));
    }

    @Test
    void findAll_returnsMappedExpenseResponses() {
        //arrange
        Expense firstExpense = new Expense("Test",
                "Test",
                new BigDecimal("10.00"),
                false);

        Expense secondExpense = new Expense("Second test",
                "Test",
                new BigDecimal("100.00"),
                false);

        List<Expense> testExpenses = List.of(firstExpense, secondExpense);

        when(expenseRepository.findAll()).thenReturn(testExpenses);

        //act
        List<ExpenseResponse> responseList = expenseService.findAll();

        assertThat(responseList).hasSize(2);
        assertThat(responseList.get(0).title()).isEqualTo("Test");
        assertThat(responseList.get(1).title()).isEqualTo("Second test");

        verify(expenseRepository).findAll();
    }

    @Test
    void findById_returnsEmptyOptionalWhenExpenseMissing() {
        //arrange
        when(expenseRepository.findById(999L)).thenReturn(Optional.empty());

        //act
        Optional<ExpenseResponse> result = expenseService.findById(999L);

        //assert
        assertThat(result).isEmpty();

        verify(expenseRepository).findById(999L);

    }

    @Test
    void update_updatesOnlyNonNullFieldsAndSaves() {
        Expense expense = new Expense("Team Lunch",
                "Food",
                new BigDecimal("48.50"),
                false);
        UpdateExpenseRequest updatedExpense = new UpdateExpenseRequest(null,
                null,
                null,
                true);

        when(expenseRepository.findById(1L)).thenReturn(Optional.of(expense));
        when(expenseRepository.save(any(Expense.class))).thenReturn(expense);

        Optional<ExpenseResponse> updated = expenseService.update(1L, updatedExpense);

        assertThat(updated).isPresent();
        assertThat(updated.get().reimbursed()).isTrue();
        assertThat(updated.get().title()).isEqualTo("Team Lunch");
        assertThat(updated.get().category()).isEqualTo("Food");
        assertThat(updated.get().amount()).isEqualByComparingTo("48.50");

        verify(expenseRepository).findById(1L);
        verify(expenseRepository).save(any(Expense.class));
    }

    @Test
    void update_returnsEmptyOptionalAndDoesNotSaveWhenMissing() {
        when(expenseRepository.findById(999L)).thenReturn(Optional.empty());

        Optional<ExpenseResponse> updatedExpense = expenseService.update(999L, new UpdateExpenseRequest(null,
                null,
                null,
                true));

        assertThat(updatedExpense).isEmpty();

        verify(expenseRepository, never()).save(any(Expense.class));
    }

    @Test
    void deleteById_returnsTrueAndDeletesWhenExpenseExists() {
        when(expenseRepository.existsById(1L)).thenReturn(Boolean.TRUE);

        boolean isDeleted = expenseService.deleteById(1L);

        assertThat(isDeleted).isTrue();

        verify(expenseRepository).deleteById(1L);

    }

    @Test
    void deleteById_returnsFalseAndDoesNotDeleteWhenMissing() {
        //arrange
        when(expenseRepository.existsById(999L)).thenReturn(false);

        //act
        boolean wasDeleted = expenseService.deleteById(999L);

        //assert
        assertThat(wasDeleted).isFalse();

        verify(expenseRepository).existsById(999L);
        verify(expenseRepository, never()).deleteById(999L);
    }

    @Test
    void findByReimbursed_returnsFilteredExpenseResponses() {
        //arrange
        Expense expense = new Expense("Random title",
                "Random",
                new BigDecimal("10.00"),
                true);
        List<Expense> reimbursedList = List.of(expense);
        when(expenseRepository.findAllByReimbursed(true)).thenReturn(reimbursedList);

        //act
        List<ExpenseResponse> reimbursedExpenses = expenseService.findByReimbursed(true);

        //assert
        assertThat(reimbursedExpenses).hasSize(1);
        assertThat(reimbursedExpenses.get(0).reimbursed()).isTrue();

        verify(expenseRepository).findAllByReimbursed(true);
        
    }
}
