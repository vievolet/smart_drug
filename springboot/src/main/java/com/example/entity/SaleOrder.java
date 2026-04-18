package com.example.entity;

import java.util.Date;

public class SaleOrder {

    private Integer orderid;
    private String orderNumber;
    private String customerName;
    private String customerPhone;
    private String staffId;
    private String staffName;
    private Date saleTime;
    private Float totalAmount;
    private Date createTime;

    public Integer getOrderid() {
        return this.orderid;
    }

    public void setOrderid(final Integer orderid) {
        this.orderid = orderid;
    }

    public String getOrderNumber() {
        return this.orderNumber;
    }

    public void setOrderNumber(final String orderNumber) {
        this.orderNumber = orderNumber;
    }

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

    public String getStaffName() {
        return this.staffName;
    }

    public void setStaffName(final String staffName) {
        this.staffName = staffName;
    }

    public Date getSaleTime() {
        return this.saleTime;
    }

    public void setSaleTime(final Date saleTime) {
        this.saleTime = saleTime;
    }

    public Float getTotalAmount() {
        return this.totalAmount;
    }

    public void setTotalAmount(final Float totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Date getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(final Date createTime) {
        this.createTime = createTime;
    }
}
