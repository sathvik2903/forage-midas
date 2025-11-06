package com.jpmc.midascore.foundation;

// Add more fields and annotations as required by your assignment/project
public class Transaction {
    private double amount;

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    @Override
    public String toString() {
        return "Transaction{amount=" + amount + "}";
    }
}
