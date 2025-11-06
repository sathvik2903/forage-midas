package com.jpmc.midascore.entity;

public class Incentive {
    private Float amount;

    public Incentive() {}

    public Incentive(Float amount) {
        this.amount = amount;
    }

    public Float getAmount() {
        return amount;
    }

    public void setAmount(Float amount) {
        this.amount = amount;
    }
}
