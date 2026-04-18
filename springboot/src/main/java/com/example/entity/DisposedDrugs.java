package com.example.entity;

import java.util.Date;

public class DisposedDrugs extends StaffInformation{

    private String actionType;
    private String remark;

    private Date actionDate;

    public Date getActionDate() {
        return this.actionDate;
    }

    public void setActionDate(final Date actionDate) {
        this.actionDate = actionDate;
    }

    public String getActionType() {
        return this.actionType;
    }

    public void setActionType(final String actionType) {
        this.actionType = actionType;
    }

    public String getRemark() {
        return this.remark;
    }

    public void setRemark(final String remark) {
        this.remark = remark;
    }
}
