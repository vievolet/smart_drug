package com.example.entity;

import java.util.Date;

public class WarehousingRecords {
    private String drugname;
    private String supplier;
    private String batchnumber;
    private Integer num;
    private String operator;
    private String operaphone;
    private Date warehousingTime;

    public String getDrugname() {
        return this.drugname;
    }

    public void setDrugname(final String drugname) {
        this.drugname = drugname;
    }

    public String getSupplier() {
        return this.supplier;
    }

    public void setSupplier(final String supplier) {
        this.supplier = supplier;
    }

    public String getBatchnumber() {
        return this.batchnumber;
    }

    public void setBatchnumber(final String batchnumber) {
        this.batchnumber = batchnumber;
    }

    public Integer getNum() {
        return this.num;
    }

    public void setNum(final Integer num) {
        this.num = num;
    }

    public String getOperator() {
        return this.operator;
    }

    public void setOperator(final String operator) {
        this.operator = operator;
    }

    public String getOperatphone() {
        return this.operaphone;
    }

    public void setOperatphone(final String operatphone) {
        this.operaphone = operatphone;
    }

    public Date getWarehousingTime() {
        return this.warehousingTime;
    }

    public void setWarehousingTime(final Date warehousingTime) {
        this.warehousingTime = warehousingTime;
    }
}
