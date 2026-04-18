package com.example.service;

import com.example.entity.DisposedDrugs;
import com.example.entity.DrugSelect;
import com.example.entity.WarningActionRecord;
import com.example.mapper.DisposedDrugsMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class DisposedDrugsService {

    @Resource

    private DisposedDrugsMapper disposedDrugsMapper;


    public PageInfo<WarningActionRecord> selectpage(Integer pageNum, Integer pageSize, String name){
        PageHelper.startPage(pageNum,pageSize);
        List<WarningActionRecord> warningActionRecordList = disposedDrugsMapper.selectAll(name);
        return PageInfo.of(warningActionRecordList);
    }
}
