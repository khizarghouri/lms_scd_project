package com.hitms.lms.model;

@FunctionalInterface
public interface LoanObserver {
    void onOverdue(Loan loan);
}
