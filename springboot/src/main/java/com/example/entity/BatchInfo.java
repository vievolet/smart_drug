package com.example.entity;

public class BatchInfo {
    private String batchnumber;
    private String productiondate;
    private String expirydate;
    private Integer stock;

    public String getBatchnumber() {
        return this.batchnumber;
    }

    public void setBatchnumber(final String batchnumber) {
        this.batchnumber = batchnumber;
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

    public Integer getStock() {
        return this.stock;
    }

    public void setStock(final Integer stock) {
        this.stock = stock;
    }
}
