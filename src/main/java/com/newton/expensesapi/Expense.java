package com.newton.expensesapi;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "expenses")
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String title;
    private String category;
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;
    @Column(nullable = false)
    private boolean reimbursed;

    protected Expense() {
    }

    public Expense(String title, String category, BigDecimal amount, boolean reimbursed) {
        this.title = title;
        this.category = category;
        this.amount = amount;
        this.reimbursed = reimbursed;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public boolean isReimbursed() {
        return reimbursed;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public void setReimbursed(boolean reimbursed) {
        this.reimbursed = reimbursed;
    }
}
