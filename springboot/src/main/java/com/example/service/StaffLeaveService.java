package com.example.service;

import com.example.entity.StaffLeave;
import com.example.mapper.StaffLeaveMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class StaffLeaveService {

    @Resource

    private StaffLeaveMapper staffLeaveMapper;
    //total 是查询的总数，list是数据列表
    //pageNum当前页码，pageSize每页个数
    public PageInfo<StaffLeave> selectAll(Integer pageNum, Integer pageSize,String employ_id) {
        PageHelper.startPage(pageNum, pageSize);
        List<StaffLeave> leaveList = staffLeaveMapper.selectAll(employ_id);
        return PageInfo.of(leaveList);
    }

    //新增数据
    public void add(StaffLeave staffLeave) {

        staffLeaveMapper.insert(staffLeave);
    }

    //PageHelper会根据设置的分页信息，从获取到的所有数据中选取对应页码的数据。例如，如果pageNum是2，pageSize是5，那么就会选取第6到第10条数据

    public void deleteById(Integer id) {
        staffLeaveMapper.deleteById(id);
    }

    public String getLeaveStatus(Integer id) {
        StaffLeave leave = staffLeaveMapper.selectById(id);
        return leave.getStatus();
    }


}
