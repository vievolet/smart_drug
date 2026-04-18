package com.example.entity;

public class SaleOrderItem {
    private Integer itemId;


    private Integer orderId;


    private Integer drugId;


    private Integer quantity;


    private Float unitPrice;


    private Float totalPrice;

    public Integer getItemId() {
        return this.itemId;
    }

    public void setItemId(final Integer itemId) {
        this.itemId = itemId;
    }

    public Integer getOrderId() {
        return this.orderId;
    }

    public void setOrderId(final Integer orderId) {
        this.orderId = orderId;
    }

    public Integer getDrugId() {
        return this.drugId;
    }

    public void setDrugId(final Integer drugId) {
        this.drugId = drugId;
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
