package com.example.service;

import com.example.entity.DrugSelect;
import com.example.entity.TableDrugSubCategoryRelData;
import com.example.mapper.DrugSelectMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class DrugSelectService {
    @Resource

    private DrugSelectMapper drugSelectMapper;

   public PageInfo<DrugSelect> selectpage(Integer pageNum,Integer pageSize,String name){
       PageHelper.startPage(pageNum,pageSize);
       List<DrugSelect> drugSelectsList = drugSelectMapper.selectAll(name);
       return PageInfo.of(drugSelectsList);
   }

   public void addDrugs(DrugSelect drugSelect){
       drugSelectMapper.addDrugs(drugSelect);
   }

   public void addDrugBatches(DrugSelect drugSelect){
       drugSelectMapper.addDrugBatches(drugSelect);
   }
   public void addDrugSubCategoryRel(List<TableDrugSubCategoryRelData> tableDrugSubCategoryRelDataList){
        drugSelectMapper.addDrugSubCategoryRel(tableDrugSubCategoryRelDataList);
   }

   public void delete(Integer drugid){
       drugSelectMapper.delete(drugid);

   }


}
