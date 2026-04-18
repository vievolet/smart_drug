package com.example.service;

import com.example.common.RoleEnum;
import com.example.entity.Account;
import com.example.entity.StaffInformation;
import com.example.exception.CustomException;
import com.example.mapper.StaffInformationMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class StaffInformationService {
@Resource

private StaffInformationMapper staffInformationMapper;
    //total 是查询的总数，list是数据列表
    //pageNum当前页码，pageSize每页个数
    public PageInfo<StaffInformation> selectPage(Integer pageNum, Integer pageSize,String name){
        PageHelper.startPage(pageNum,pageSize);//PageHelper插件提供的一个方法，用于设置分页信息。当你调用这个方法后，MyBatis就会自动将接下来的查询结果进行分页
        List<StaffInformation> staffInformationList = staffInformationMapper.selectAll(name);
        return PageInfo.of(staffInformationList);//这个方法将staffInformationList列表封装在PageInfo对象中，并返回。PageInfo是一个分页信息类，它包含了当前页的数据列表、总的数据条数、当前页码、每页的数据条数等分页信息
    }

    public void updateDrug(StaffInformation staffInformation) {
        staffInformationMapper.updateDrug(staffInformation);

    }
    public void updateDrugBatches(StaffInformation staffInformation) {
        staffInformationMapper.updateDrugBatches(staffInformation);

    }

    public void deleteById(Integer staffId) {
        staffInformationMapper.deleteById(staffId);
    }
    //PageHelper会根据设置的分页信息，从获取到的所有数据中选取对应页码的数据。例如，如果pageNum是2，pageSize是5，那么就会选取第6到第10条数据。



    //测试
    //登录
    public Account login(Account account){
        account.setStaffname(account.getUsername());
        Account dbStaff = staffInformationMapper.selectByUsername(account.getStaffname());
        if(dbStaff == null){
            //没用户
            throw new CustomException("账号或密码错误");
        }
        //如果查到账号，就比较密码
        //将表单传来的密码和数据库密码比较
        if(!account.getPassword().equals(dbStaff.getStaffpassword())){
            //不匹配就报错
            throw new CustomException("账号或密码错误");
        }
        return dbStaff;
    }


    //注册
    public void register(Account account) {

        StaffInformation staffInformation= new StaffInformation();

        account.setStaffname(account.getUsername());

        staffInformation.setStaffname(account.getStaffname());
        staffInformation.setStaffpassword(account.getPassword());
        this.AddStaff(staffInformation);
    }

    private void AddStaff(StaffInformation staffInformation) {
        StaffInformation dbStaff = staffInformationMapper.selectByUsername(staffInformation.getStaffname());
        if(dbStaff!=null){
            throw new CustomException("账号已存在");
        }

        staffInformation.setRole(RoleEnum.STAFF.name());
        staffInformationMapper.InsertStaff(staffInformation);
    }
}





