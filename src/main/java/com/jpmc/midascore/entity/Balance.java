package com.jpmc.midascore.entity;

public class Balance {
    private Long userId;
    private Float balance;

    public Balance() {}

    public Balance(Long userId, Float balance) {
        this.userId = userId;
        this.balance = balance;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Float getBalance() {
        return balance;
    }

    public void setBalance(Float balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Balance{userId=" + userId + ", balance=" + balance + "}";
    }
}
