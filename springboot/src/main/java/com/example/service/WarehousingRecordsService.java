package com.example.service;

import com.example.common.Result;
import com.example.entity.DrugSelect;
import com.example.entity.WarehousingRecords;
import com.example.mapper.WarehousingRecordsMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.annotation.Resource;
import java.util.List;


@Service
public class WarehousingRecordsService {


    @Resource
    private WarehousingRecordsMapper warehousingRecordsMapper;


    public PageInfo<WarehousingRecords> selectpage(Integer pageNum,Integer pageSize,String name){
        PageHelper.startPage(pageNum,pageSize);
        List<WarehousingRecords> warehousingRecordsList = warehousingRecordsMapper.selectAll(name);
        return PageInfo.of(warehousingRecordsList);
    }
}
