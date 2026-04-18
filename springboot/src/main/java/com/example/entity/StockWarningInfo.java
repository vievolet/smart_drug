package com.example.entity;
import java.util.List;
public class StockWarningInfo {
    private Integer drugid;
    private String drugname;
    private String manufacturer;
    private String specification;
    private Integer totalStock;
    private Integer batchCount;
    private List<BatchInfo> batches;

    private String approvalnumber;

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

    public Integer getTotalStock() {
        return this.totalStock;
    }

    public void setTotalStock(final Integer totalStock) {
        this.totalStock = totalStock;
    }

    public Integer getBatchCount() {
        return this.batchCount;
    }

    public void setBatchCount(Integer batchCount) {
        this.batchCount = batchCount;
    }

    public List<BatchInfo> getBatches() {
        return this.batches;
    }

    public void setBatches(List<BatchInfo> batches) {
        this.batches = batches;
    }

    public String getApprovalnumber() {
        return this.approvalnumber;
    }

    public void setApprovalnumber(final String approvalnumber) {
        this.approvalnumber = approvalnumber;
    }

    public Float getPrice() {
        return this.price;
    }

    public void setPrice(final Float price) {
        this.price = price;
    }
}
