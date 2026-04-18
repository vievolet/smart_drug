package com.example.vo;

import lombok.Data;

import java.util.List;

@Data
public class BatchSaleRequest {
    private String customerName;
    private String customerPhone;
    private String staffId;
    private Float totalAmount;
    private List<SaleItemRequest> items;

    public String getCustomerName() {
        return this.customerName;
    }

    public void setCustomerName(final String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerPhone() {
        return this.customerPhone;
    }

    public void setCustomerPhone(final String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public String getStaffId() {
        return this.staffId;
    }

    public void setStaffId(final String staffId) {
        this.staffId = staffId;
    }

    public Float getTotalAmount() {
        return this.totalAmount;
    }

    public void setTotalAmount(final Float totalAmount) {
        this.totalAmount = totalAmount;
    }

    public List<SaleItemRequest> getItems() {
        return this.items;
    }

    public void setItems(final List<SaleItemRequest> items) {
        this.items = items;
    }
}

