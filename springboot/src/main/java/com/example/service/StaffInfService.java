package com.example.service;

import com.example.entity.Admin;
import com.example.entity.StaffInformation;
import com.example.entity.StaffLeave;
import com.example.mapper.AdminInfMapper;
import com.example.mapper.StaffInfMapper;
import com.example.mapper.StaffLeaveMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class StaffInfService {
    @Resource

    private StaffInfMapper staffInfMapper;

    public PageInfo<StaffInformation> selectAll(Integer pageNum, Integer pageSize, String staffId) {
        PageHelper.startPage(pageNum, pageSize);
        List<StaffInformation> list = staffInfMapper.selectAll(staffId);
        return PageInfo.of(list);
    }

    //新增数据
    public void add(StaffInformation staffInformation) {

        staffInfMapper.updateById(staffInformation);
    }
}
