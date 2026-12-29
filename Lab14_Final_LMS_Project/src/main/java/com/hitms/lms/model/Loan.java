package com.hitms.lms.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/** Subject that notifies registered observers when a loan is overdue (Observer pattern). */
public class Loan {
    private final LibraryItem item;
    private final String memberName;
    private final LocalDate dueDate;
    private final List<LoanObserver> observers = new ArrayList<>();

    public Loan(LibraryItem item, String memberName, LocalDate issueDate) {
        this.item = item;
        this.memberName = memberName;
        this.dueDate = issueDate.plusDays(item.getLoanPeriodDays());
    }

    public LibraryItem getItem() {
        return item;
    }

    public String getMemberName() {
        return memberName;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public int getDaysOverdue(LocalDate today) {
        return (int) Math.max(0, ChronoUnit.DAYS.between(dueDate, today));
    }

    public void addObserver(LoanObserver observer) {
        observers.add(observer);
    }

    /** Notifies every observer if the loan is overdue on the given day. */
    public void notifyIfOverdue(LocalDate today) {
        if (getDaysOverdue(today) > 0) {
            for (LoanObserver observer : observers) {
                observer.onOverdue(this);
            }
        }
    }
}
