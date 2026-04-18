package com.example.vo;

import lombok.Data;

import java.util.Date;

@Data
public class SaleRecordVO {
    private Integer orderId;
    private String orderNumber;
    private Integer drugId;
    private String drugname;
    private String manufacturer;
    private String specification;
    private Integer quantity;
    private Float price;
    private Float totalPrice;
    private Date saleTime;
    private String customerName;
    private String customerPhone;
    private String staffName;

    public Integer getOrderId() {
        return this.orderId;
    }

    public void setOrderId(final Integer orderId) {
        this.orderId = orderId;
    }

    public String getOrderNumber() {
        return this.orderNumber;
    }

    public void setOrderNumber(final String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public Integer getDrugId() {
        return this.drugId;
    }

    public void setDrugId(final Integer drugId) {
        this.drugId = drugId;
    }

    public String getDrugname() {
        return this.drugname;
    }

    public void setDrugname(final String drugname) {
        this.drugname = drugname;
    }

    public String getManufacturer() {
        return this.manufacturer;
    }

    public void setManufacturer(final String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getSpecification() {
        return this.specification;
    }

    public void setSpecification(final String specification) {
        this.specification = specification;
    }

    public Integer getQuantity() {
        return this.quantity;
    }

    public void setQuantity(final Integer quantity) {
        this.quantity = quantity;
    }

    public Float getPrice() {
        return this.price;
    }

    public void setPrice(final Float price) {
        this.price = price;
    }

    public Float getTotalPrice() {
        return this.totalPrice;
    }

    public void setTotalPrice(final Float totalPrice) {
        this.totalPrice = totalPrice;
    }

    public Date getSaleTime() {
        return this.saleTime;
    }

    public void setSaleTime(final Date saleTime) {
        this.saleTime = saleTime;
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

    public String getStaffName() {
        return this.staffName;
    }

    public void setStaffName(final String staffName) {
        this.staffName = staffName;
    }
}