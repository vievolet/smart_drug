package com.example.entity;

public class WarningActionRecord {
    private String drugname;
    private String manufacturer;
    private String specification;
    private String approvalnumber;
    private String batchnumber;
    private String expirydate;
    private String actionType;
    private String actiondate;
    private String remark;

    private Integer stock;

    public Integer getStock() {
        return this.stock;
    }

    public void setStock(final Integer stock) {
        this.stock = stock;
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

    public String getApprovalnumber() {
        return this.approvalnumber;
    }

    public void setApprovalnumber(final String approvalnumber) {
        this.approvalnumber = approvalnumber;
    }

    public String getBatchnumber() {
        return this.batchnumber;
    }

    public void setBatchnumber(final String batchnumber) {
        this.batchnumber = batchnumber;
    }

    public String getExpirydate() {
        return this.expirydate;
    }

    public void setExpirydate(final String expirydate) {
        this.expirydate = expirydate;
    }

    public String getActionType() {
        return this.actionType;
    }

    public void setActionType(final String actionType) {
        this.actionType = actionType;
    }

    public String getActiondate() {
        return this.actiondate;
    }

    public void setActiondate(final String actiondate) {
        this.actiondate = actiondate;
    }

    public String getRemark() {
        return this.remark;
    }

    public void setRemark(final String remark) {
        this.remark = remark;
    }
}
