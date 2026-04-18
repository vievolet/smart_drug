package com.example.vo;

import lombok.Data;


@Data
public class SaleItemRequest {
    private Integer drugid;
    private Integer quantity;
    private Float unitPrice;
    private Float totalPrice;

    public Integer getDrugid() {
        return this.drugid;
    }

    public void setDrugid(final Integer drugid) {
        this.drugid = drugid;
    }

    public Integer getQuantity() {
        return this.quantity;
    }

    public void setQuantity(final Integer quantity) {
        this.quantity = quantity;
    }

    public Float getUnitPrice() {
        return this.unitPrice;
    }

    public void setUnitPrice(final Float unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Float getTotalPrice() {
        return this.totalPrice;
    }

    public void setTotalPrice(final Float totalPrice) {
        this.totalPrice = totalPrice;
    }
}
