package com.example.service;

import com.example.entity.AdminLeave;
import com.example.entity.StaffInformation;
import com.example.entity.StaffLeave;
import com.example.mapper.AdminLeaveMapper;
import com.example.mapper.StaffLeaveMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;


@Service
public class AdminLeaveService {

        @Resource

        private AdminLeaveMapper adminLeaveMapper;
        //total 是查询的总数，list是数据列表
        //pageNum当前页码，pageSize每页个数
        public PageInfo<AdminLeave> selectAll(Integer pageNum, Integer pageSize) {
            PageHelper.startPage(pageNum, pageSize);
            List<AdminLeave> leaveList = adminLeaveMapper.selectAll();
            return PageInfo.of(leaveList);
        }

    public void updateById(AdminLeave adminLeave) {
        adminLeaveMapper.updateById(adminLeave);
    }

    public void UupdateById(AdminLeave adminLeave) {
        adminLeaveMapper.UupdateById(adminLeave);
    }
}
