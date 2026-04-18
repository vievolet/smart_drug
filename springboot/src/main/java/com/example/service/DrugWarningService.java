package com.example.service;


import com.example.entity.*;
import com.example.mapper.DrugWarningMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class DrugWarningService {



    @Autowired
    DrugWarningMapper drugWarningMapper;

    public List<DrugWarning> selectExpiryWarning(Integer expirywarning){
       return drugWarningMapper.selectExpiryWarning(expirywarning);
    }


    public List<StockWarningInfo> getStockWarningList(Integer threshold) {
        // 获取库存低于阈值的药品列表
        List<StockWarningInfo> warningList = drugWarningMapper.getStockWarningList(threshold);

        // 获取每个药品的批次详情
        for (StockWarningInfo info : warningList) {
            List<BatchInfo> batches = drugWarningMapper.getBatchesByDrugName(info.getDrugname());
            info.setBatches(batches);
        }

        return warningList;
    }


    public DrugWarningSettings getWarningSettings() {
        return drugWarningMapper.getWarningSettings();
    }


    public void updateWarningSettings(DrugWarningSettings drugWarningSettings) {
        drugWarningMapper.updateWarningSettings(drugWarningSettings);
    }


    public void addhandleExpiryWarning(WarningActionRecord warningActionRecord) {
        drugWarningMapper.addhandleExpiryWarning(warningActionRecord);
    }

    public void deleteWarningByDrugName(String batchnumber) {
        // 根据药品名称查询药品ID
        Integer drugid = drugWarningMapper.selectDrugIdByName(batchnumber);

        if (drugid == null) {
            throw new RuntimeException("未找到该药品信息");
        }

        // 根据药品ID删除预警记录
        drugWarningMapper.deleteWarningByDrugId(drugid);
    }
}
