package com.example.entity;

public class Drug{
    private Integer drugid; // 药品ID
    private String drugname; // 药品名
    private String manufacturer;
    private String specification;
    private String approvalnumber;
    private String productiondate;
    private String expirydate;
    private String batchnumber;
    private Integer stock;
    private Float price;

    public Integer getDrugid() {
        return this.drugid;
    }

    public void setDrugid(final Integer drugid) {
        this.drugid = drugid;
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

    public String getProductiondate() {
        return this.productiondate;
    }

    public void setProductiondate(final String productiondate) {
        this.productiondate = productiondate;
    }

    public String getExpirydate() {
        return this.expirydate;
    }

    public void setExpirydate(final String expirydate) {
        this.expirydate = expirydate;
    }

    public String getBatchnumber() {
        return this.batchnumber;
    }

    public void setBatchnumber(final String batchnumber) {
        this.batchnumber = batchnumber;
    }

    public Integer getStock() {
        return this.stock;
    }

    public void setStock(final Integer stock) {
        this.stock = stock;
    }

    public Float getPrice() {
        return this.price;
    }

    public void setPrice(final Float price) {
        this.price = price;
    }
}
