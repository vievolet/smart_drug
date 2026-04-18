package com.example.service;

import com.example.entity.Admin;
import com.example.entity.StaffLeave;
import com.example.mapper.AdminInfMapper;
import com.example.mapper.StaffLeaveMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class AdminInfService {
    @Resource

    private AdminInfMapper adminInfMapper;

    public PageInfo<Admin> selectAll(Integer pageNum, Integer pageSize,String username) {
        PageHelper.startPage(pageNum, pageSize);
        List<Admin> list = adminInfMapper.selectAll(username);
        return PageInfo.of(list);
    }

    //新增数据
    public void add(Admin admin) {

        adminInfMapper.updateById(admin);
    }
}
