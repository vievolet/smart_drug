package com.example.entity;

import java.util.List;

public class DrugWarning extends DrugSelect{

    public Integer totalStock;
    public Integer batchCount;

    public List<DrugBatch> batches;

    public Integer getTotalStock() {
        return this.totalStock;
    }

    public void setTotalStock(final Integer totalStock) {
        this.totalStock = totalStock;
    }

    public Integer getBatchCount() {
        return this.batchCount;
    }

    public void setBatchCount(final Integer batchCount) {
        this.batchCount = batchCount;
    }

    public List<DrugBatch> getBatches() {
        return this.batches;
    }

    public void setBatches(final List<DrugBatch> batches) {
        this.batches = batches;
    }


    public class DrugBatch {
        private String batchnumber;
        private String productiondate;
        private String expirydate;
        private Integer stock;

        // Getters 和 Setters 方法
        public String getBatchnumber() {
            return batchnumber;
        }

        public void setBatchnumber(String batchnumber) {
            this.batchnumber = batchnumber;
        }

        public String getProductiondate() {
            return productiondate;
        }

        public void setProductiondate(String productiondate) {
            this.productiondate = productiondate;
        }

        public String getExpirydate() {
            return expirydate;
        }

        public void setExpirydate(String expirydate) {
            this.expirydate = expirydate;
        }

        public Integer getStock() {
            return stock;
        }

        public void setStock(Integer stock) {
            this.stock = stock;
        }

    }
}
