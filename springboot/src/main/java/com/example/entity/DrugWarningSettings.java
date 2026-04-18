package com.example.entity;

public class DrugWarningSettings {

    private Integer expiryDays;
    private Integer stockThreshold;

    public Integer getExpiryDays() {
        return this.expiryDays;
    }

    public void setExpiryDays(final Integer expiryDays) {
        this.expiryDays = expiryDays;
    }

    public Integer getStockThreshold() {
        return this.stockThreshold;
    }

    public void setStockThreshold(final Integer stockThreshold) {
        this.stockThreshold = stockThreshold;
    }
}
